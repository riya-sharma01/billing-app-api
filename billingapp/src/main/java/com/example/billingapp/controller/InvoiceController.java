package com.example.billingapp.controller;

import com.example.billingapp.model.Invoice;
import com.example.billingapp.service.DashboardService;
import com.example.billingapp.service.InvoiceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {

    private final InvoiceService invoiceService;
    private final DashboardService dashboardService;

    public InvoiceController(InvoiceService invoiceService, DashboardService dashboardService) {
        this.invoiceService = invoiceService;
        this.dashboardService = dashboardService;
    }

    // Get all invoices
    @GetMapping
    public ResponseEntity<List<Invoice>> getAllInvoices() {
        List<Invoice> invoices = dashboardService.getAllInvoices();
        return ResponseEntity.ok(invoices);
    }

    // Get all paid invoices
    @GetMapping("/paid")
    public ResponseEntity<List<Invoice>> getPaidInvoices() {
        List<Invoice> invoices = dashboardService.getPaidInvoices();
        return ResponseEntity.ok(invoices);
    }

    // Get all unpaid invoices
    @GetMapping("/unpaid")
    public ResponseEntity<List<Invoice>> getUnpaidInvoices() {
        List<Invoice> invoices = dashboardService.getUnpaidInvoices();
        return ResponseEntity.ok(invoices);
    }

    // Get all overdue invoices
    @GetMapping("/overdue")
    public ResponseEntity<List<Invoice>> getOverdueInvoices() {
        List<Invoice> invoices = dashboardService.getOverdueInvoices();
        return ResponseEntity.ok(invoices);
    }

    // Create a new invoice
    @PostMapping
    public ResponseEntity<Invoice> createInvoice(@RequestBody Invoice invoice) {
        Invoice savedInvoice = invoiceService.saveInvoice(invoice);
        return ResponseEntity.ok(savedInvoice);
    }

    // Mark an invoice as paid
    @PatchMapping("/{id}/pay")
    public ResponseEntity<Invoice> markInvoiceAsPaid(@PathVariable Long id) {
        return invoiceService.getAllInvoices().stream()
                .filter(inv -> inv.getId().equals(id))
                .findFirst()
                .map(invoice -> {
                    invoice.setPaid(true);
                    Invoice updatedInvoice = invoiceService.saveInvoice(invoice);
                    return ResponseEntity.ok(updatedInvoice);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}