package com.abdevs29.BookMovie.model;

import com.abdevs29.BookMovie.model.constant.ShowSeatStatus;
import jakarta.persistence.Entity;

@Entity
public class ShowSeat extends BaseModel{
    private Show show;
    private Seat seat;
    private ShowSeatStatus showSeatStatus;
}
