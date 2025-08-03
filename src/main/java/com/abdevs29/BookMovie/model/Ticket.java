package com.abdevs29.BookMovie.model;

import com.abdevs29.BookMovie.model.constant.ShowSeatStatus;
import jakarta.persistence.Entity;

import java.util.List;

@Entity
public class Ticket extends BaseModel{
    private Show show;
    private ShowSeat showSeat;
    private Payment payment;
    private List<Transaction> transactions;
}
