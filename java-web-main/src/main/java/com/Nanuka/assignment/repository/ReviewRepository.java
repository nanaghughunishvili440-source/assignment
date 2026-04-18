package com.Nanuka.assignment.repository;

import com.Nanuka.assignment.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Long> {
}