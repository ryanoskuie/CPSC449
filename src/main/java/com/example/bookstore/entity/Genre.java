package com.example.bookstore.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

public class Genre {
    private Integer id;
    private String name;
    private List<Book> books;
}
