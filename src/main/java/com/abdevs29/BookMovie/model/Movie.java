package com.abdevs29.BookMovie.model;

import com.abdevs29.BookMovie.model.constant.MovieFeature;
import jakarta.persistence.Entity;

import java.util.List;

@Entity
public class Movie extends BaseModel{
    private String name;
    private String language;
    private String runTime;
    private List<MovieFeature> movieFeatures;
}
