package com.example.billingapp.service;

import com.example.billingapp.model.Invoice;
import com.example.billingapp.repository.InvoiceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;

    public InvoiceService(InvoiceRepository invoiceRepository) {
        this.invoiceRepository = invoiceRepository;
    }

    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    public List<Invoice> getPaidInvoices() {
        return invoiceRepository.findByPaidTrue();
    }

    public List<Invoice> getUnpaidInvoices() {
        return invoiceRepository.findByPaidFalse();
    }

    public List<Invoice> getOverdueInvoices() {
        return invoiceRepository.findByPaidFalse().stream()
                .filter(invoice -> invoice.getDueDate().isBefore(java.time.LocalDate.now()))
                .collect(Collectors.toList());
    }

    public Invoice saveInvoice(Invoice invoice) {
        return invoiceRepository.save(invoice);
    }
}