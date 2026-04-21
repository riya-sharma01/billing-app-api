package com.example.billingapp.controller;

import com.example.billingapp.model.Invoice;
import com.example.billingapp.service.DashboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    // Get all invoices
    @GetMapping("/invoices")
    public ResponseEntity<List<Invoice>> getAllInvoices() {
        List<Invoice> invoices = dashboardService.getAllInvoices();
        return ResponseEntity.ok(invoices);
    }

    // Get all paid invoices
    @GetMapping("/invoices/paid")
    public ResponseEntity<List<Invoice>> getPaidInvoices() {
        List<Invoice> invoices = dashboardService.getPaidInvoices();
        return ResponseEntity.ok(invoices);
    }

    // Get all unpaid invoices
    @GetMapping("/invoices/unpaid")
    public ResponseEntity<List<Invoice>> getUnpaidInvoices() {
        List<Invoice> invoices = dashboardService.getUnpaidInvoices();
        return ResponseEntity.ok(invoices);
    }

    // Get all overdue invoices
    @GetMapping("/invoices/overdue")
    public ResponseEntity<List<Invoice>> getOverdueInvoices() {
        List<Invoice> invoices = dashboardService.getOverdueInvoices();
        return ResponseEntity.ok(invoices);
    }

    // Get dashboard summary (counts)
    @GetMapping("/summary")
    public ResponseEntity<?> getDashboardSummary() {
        long total = dashboardService.getAllInvoices().size();
        long paid = dashboardService.getPaidInvoices().size();
        long unpaid = dashboardService.getUnpaidInvoices().size();
        long overdue = dashboardService.getOverdueInvoices().size();

        var summary = new java.util.HashMap<String, Long>();
        summary.put("totalInvoices", total);
        summary.put("paidInvoices", paid);
        summary.put("unpaidInvoices", unpaid);
        summary.put("overdueInvoices", overdue);

        return ResponseEntity.ok(summary);
    }
}