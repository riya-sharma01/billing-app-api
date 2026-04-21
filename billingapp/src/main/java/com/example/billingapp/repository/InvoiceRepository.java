package com.example.billingapp.repository;

import com.example.billingapp.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long> {

    // Fetch all paid invoices
    List<Invoice> findByPaidTrue();

    // Fetch all unpaid invoices
    List<Invoice> findByPaidFalse();
}