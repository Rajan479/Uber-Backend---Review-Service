package com.example.uberreviewservice.adapters;

import com.example.uberprojectentityservice.models.Review;
import com.example.uberreviewservice.dtos.ResponseReviewDto;
import org.springframework.stereotype.Component;

@Component
public class ReviewToResponseReviewDtoImple implements ReviewToResponseReviewDto {

    @Override
    public ResponseReviewDto convertReviewToResponseReviewDto(Review review) {
        if(review == null){
            return null;
        }

        ResponseReviewDto responseReviewDto = ResponseReviewDto.builder()
                .reviewId(review.getId())
                .content(review.getContent())
                .rating(review.getRating())
                .bookingId(review.getBooking().getId())
                .createdAt(review.getCreatedAt())
                .updatedAt(review.getUpdatedAt())
                .build();

        return responseReviewDto;
    }
}
