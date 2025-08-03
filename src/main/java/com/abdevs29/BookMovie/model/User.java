package com.abdevs29.BookMovie.model;

import jakarta.persistence.Entity;

import java.util.List;

@Entity
public class User extends BaseModel{
    private String name;
    private String email;
    private String phone;
    private String password;
    private List<Ticket> tickets;
}
