package com.example.billingapp.service;

import com.example.billingapp.model.Payment;
import com.example.billingapp.model.Invoice;
import com.example.billingapp.repository.PaymentRepository;
import com.example.billingapp.repository.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private InvoiceRepository invoiceRepository;

    public Payment createPayment(Payment payment) {
        Invoice invoice = invoiceRepository.findById(payment.getInvoice().getId())
                .orElseThrow(() -> new RuntimeException("Invoice not found"));

        if (payment.getAmount() <= 0) {
            throw new RuntimeException("Payment amount must be positive");
        }

        if (payment.getPaymentDate().isAfter(LocalDate.now())) {
            throw new RuntimeException("Payment date cannot be in the future");
        }

        payment.setInvoice(invoice);
        return paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }
}