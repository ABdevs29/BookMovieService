package com.abdevs29.BookMovie.model;

import com.abdevs29.BookMovie.model.constant.PaymentStatus;
import jakarta.persistence.Entity;

@Entity
public class Payment extends BaseModel{
    private Ticket ticket;
    private double amount;
    private PaymentStatus paymentStatus;
}
