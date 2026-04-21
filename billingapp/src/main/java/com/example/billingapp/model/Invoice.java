package com.example.billingapp.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;
    private double amount;
    private LocalDate dueDate;
    private boolean paid;

    @ManyToOne
    private Customer customer;

    // Default constructor
    public Invoice() {}

    // Constructor used in CommandLineRunner
    public Invoice(String description, double amount, LocalDate dueDate, boolean paid) {
        this.description = description;
        this.amount = amount;
        this.dueDate = dueDate;
        this.paid = paid;
    }

    // Getters and setters
    public Long getId() { return id; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public boolean isPaid() { return paid; }
    public void setPaid(boolean paid) { this.paid = paid; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
}