package org.example.facturationspringboot.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Embeddable
public class InvoiceLine {
    @NotBlank
    private String description;

    @NotNull @Min(1)
    private Integer quantity;

    @NotNull
    private BigDecimal unitPrice; // HT

    @NotNull
    private BigDecimal tvaRate; // ex: 0, 5.5, 10, 20 (stockez en pourcentage)

    public BigDecimal lineTotalHT() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    public BigDecimal lineTotalTVA() {
        return lineTotalHT().multiply(tvaRate).divide(BigDecimal.valueOf(100));
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getTvaRate() {
        return tvaRate;
    }

    public void setTvaRate(BigDecimal tvaRate) {
        this.tvaRate = tvaRate;
    }
}
