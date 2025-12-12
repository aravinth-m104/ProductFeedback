package com.productapi.product.Repository;

import com.productapi.product.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeedbackRepository  extends JpaRepository<Feedback, Integer> {
    List<Feedback> findByName(String name);
}
