package com.example.uberreviewservice.services;

import com.example.uberprojectentityservice.models.Review;
import com.example.uberreviewservice.repositories.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewServiceImple implements ReviewService {

    private final ReviewRepository reviewRepository;
    public ReviewServiceImple(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    @Override
    public Review createReview(Review review) {
        Review newReview = Review.builder()
                .content(review.getContent())
                .rating(review.getRating())
                .booking(review.getBooking())
                .build();
        return reviewRepository.save(newReview);
    }

    @Override
    public List<Review> getAllReviews() {
        List<Review> reviews = reviewRepository.findAll();
        return reviews;
    }

//    @Override
//    public Boolean deleteReviewById(long id) {
//        Optional<Review> review = reviewRepository.findById(id);
//        reviewRepository.delete(review);
//        return true;
//    }

    @Override
    public Review updateReview(long id, Review review) {
        Optional<Review> review1 = reviewRepository.findReviewById(id);
        if(review.getContent() != null) review1.get().setContent(review.getContent());
        if(review.getRating() != 0.0) review1.get().setRating(review.getRating());
        return reviewRepository.save(review1.get());
    }

    @Override
    public Optional<Review> findReviewById(long id) {
        return reviewRepository.findReviewById(id);
    }
}
