package com.example.uberreviewservice.adapters;

import com.example.uberprojectentityservice.models.Review;
import com.example.uberreviewservice.dtos.ResponseReviewDto;

public interface ReviewToResponseReviewDto {

    ResponseReviewDto convertReviewToResponseReviewDto(Review review);

}
