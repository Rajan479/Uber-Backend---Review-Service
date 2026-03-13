package com.example.uberreviewservice.services;

import com.example.uberprojectentityservice.models.Review;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface ReviewService {

    Review createReview(Review review);

    List<Review> getAllReviews();

//    Boolean deleteReviewById(long id);

    Review updateReview(long id,Review review);

    Optional<Review> findReviewById(long id);
}
