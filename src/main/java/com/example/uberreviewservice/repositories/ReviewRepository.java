package com.example.uberreviewservice.repositories;

import com.example.uberprojectentityservice.models.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    Integer countAllByRatingIsLessThanEqual(Double rating); // This give the ratings of review that are less than or equal to given rating

    List<Review> findAllByRatingIsLessThanEqual(Double rating);

    Optional<Review> findReviewById(long id);

}
