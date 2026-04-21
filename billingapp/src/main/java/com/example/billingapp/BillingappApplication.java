package com.example.billingapp;

import com.example.billingapp.model.Customer;
import com.example.billingapp.model.Invoice;
import com.example.billingapp.model.Payment;
import com.example.billingapp.service.CustomerService;
import com.example.billingapp.service.InvoiceService;
import com.example.billingapp.service.PaymentService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class BillingappApplication {

    public static void main(String[] args) {
        SpringApplication.run(BillingappApplication.class, args);
    }

    @Bean
    CommandLineRunner loadSampleData(CustomerService customerService, InvoiceService invoiceService, PaymentService paymentService) {
        return args -> {
            // 1 Create customers
            Customer c1 = customerService.createCustomer(new Customer("Acme Ltd", "acme@example.com"));
            Customer c2 = customerService.createCustomer(new Customer("BlueTech", "blue@example.com"));
            Customer c3 = customerService.createCustomer(new Customer("GreenCorp", "green@example.com"));

            // 2 Create invoices
            Invoice i1 = invoiceService.saveInvoice(new Invoice("Website Design", 1000, LocalDate.now().plusDays(5), false));
            i1.setCustomer(c1);
            Invoice i2 = invoiceService.saveInvoice(new Invoice("Hosting Fee", 500, LocalDate.now().minusDays(2), false)); // overdue
            i2.setCustomer(c2);
            Invoice i3 = invoiceService.saveInvoice(new Invoice("Maintenance", 1500, LocalDate.now(), true)); // paid
            i3.setCustomer(c3);

            invoiceService.saveInvoice(i1);
            invoiceService.saveInvoice(i2);
            invoiceService.saveInvoice(i3);

            // 3️ Create payments
            paymentService.createPayment(new Payment(i3, LocalDate.now(), 1500, "CARD", "TXN1001"));
            paymentService.createPayment(new Payment(i1, LocalDate.now(), 500, "MPESA", "TXN1002")); // partially paid
        };
    }
}