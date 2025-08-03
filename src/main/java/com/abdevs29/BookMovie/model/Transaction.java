package com.abdevs29.BookMovie.model;

import com.abdevs29.BookMovie.model.constant.TransactionStatus;
import jakarta.persistence.Entity;

@Entity
public class Transaction {
    private String paymentMode;
    private double amount;
    private TransactionStatus transactionStatus;
}
