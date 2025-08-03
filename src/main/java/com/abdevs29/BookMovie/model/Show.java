package com.abdevs29.BookMovie.model;

import jakarta.persistence.Entity;

import java.time.LocalDateTime;
import java.util.List;

@Entity
public class Show extends BaseModel{
    private String name;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Movie movie;
    private Auditorium auditorium;
    private List<ShowSeat> showSeats;
}
