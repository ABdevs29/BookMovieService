package com.abdevs29.BookMovie.model;

import jakarta.persistence.Entity;

import java.util.List;

@Entity
public class City extends BaseModel {
    private String name;
    private List<Theatre> theatres;
}
