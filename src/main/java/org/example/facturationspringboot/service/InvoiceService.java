package org.example.facturationspringboot.service;



import org.example.facturationspringboot.entity.Invoice;
import org.example.facturationspringboot.entity.InvoiceLine;
import org.example.facturationspringboot.repository.ClientRepository;
import org.example.facturationspringboot.repository.InvoiceRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Set;

@Service
public class InvoiceService {
    private final InvoiceRepository invoiceRepository;
    private final ClientRepository clientRepository;
    private final Set<BigDecimal> allowedTva = Set.of(
            BigDecimal.valueOf(0), BigDecimal.valueOf(5.5),
            BigDecimal.valueOf(10), BigDecimal.valueOf(20)
    );

    public InvoiceService(InvoiceRepository invoiceRepository, ClientRepository clientRepository) {
        this.invoiceRepository = invoiceRepository;
        this.clientRepository = clientRepository;
    }

    @Transactional
    public Invoice createInvoice(Invoice invoice, Long clientId) {
        var client = clientRepository.findById(clientId)
                .orElseThrow(() -> new EntityNotFoundException("Client not found"));

        if (invoice.getLines() == null || invoice.getLines().isEmpty()) {
            throw new IllegalArgumentException("Invoice must have at least one line");
        }

        // Valider les champs non vides
        for (InvoiceLine l : invoice.getLines()) {
            if (!allowedTva.contains(l.getTvaRate())) {
                throw new IllegalArgumentException("Invalid TVA rate: " + l.getTvaRate());
            }
        }

        invoice.setClient(client);
        invoice.recalcTotals();
        return invoiceRepository.save(invoice);
    }
}

