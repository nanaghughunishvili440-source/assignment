package com.Nanuka.assignment.repository;

import com.Nanuka.assignment.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}