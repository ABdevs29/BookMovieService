package com.abdevs29.BookMovie.model;

import com.abdevs29.BookMovie.model.constant.AuditoriumFeature;
import jakarta.persistence.Entity;

import java.util.List;

@Entity
public class Auditorium extends BaseModel{
    private String name;
    private List<Seat> seats;
    private List<AuditoriumFeature> auditoriumFeatures;
}
