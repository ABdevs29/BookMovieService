package com.abdevs29.BookMovie.model;

import com.abdevs29.BookMovie.model.constant.SeatStatus;
import com.abdevs29.BookMovie.model.constant.SeatType;
import jakarta.persistence.Entity;

@Entity
public class Seat extends BaseModel{
    private String seatNumber;
    private SeatType seatType;
    private SeatStatus seatStatus;
}
