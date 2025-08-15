package org.example.facturationspringboot.repository;

import org.example.facturationspringboot.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {}
