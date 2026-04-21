package com.example.billingapp.service;

import com.example.billingapp.model.Invoice;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DashboardService {

    private final InvoiceService invoiceService;

    public DashboardService(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    public List<Invoice> getAllInvoices() {
        return invoiceService.getAllInvoices();
    }

    public List<Invoice> getPaidInvoices() {
        return invoiceService.getPaidInvoices();
    }

    public List<Invoice> getUnpaidInvoices() {
        return invoiceService.getUnpaidInvoices();
    }

    public List<Invoice> getOverdueInvoices() {
        return invoiceService.getOverdueInvoices();
    }
}