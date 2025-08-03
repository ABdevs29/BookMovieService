package com.abdevs29.BookMovie.model;

import jakarta.persistence.Entity;

import java.util.List;

@Entity
public class Theatre extends BaseModel{
    private String name;
    private String address;
    private List<Auditorium> auditoriums;
}
