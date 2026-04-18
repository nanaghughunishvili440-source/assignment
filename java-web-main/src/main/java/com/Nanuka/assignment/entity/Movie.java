package com.Nanuka.assignment.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String genre;

    @OneToMany(mappedBy = "movie")
    private List<Review> reviews;
}