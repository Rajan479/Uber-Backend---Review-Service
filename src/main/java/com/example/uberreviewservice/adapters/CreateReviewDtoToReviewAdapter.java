package com.example.uberreviewservice.adapters;

import com.example.uberprojectentityservice.models.Review;
import com.example.uberreviewservice.dtos.CreateReviewDto;


public interface CreateReviewDtoToReviewAdapter {

    Review createReviewDtoToReview(CreateReviewDto createReviewDto);

}
