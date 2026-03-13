package com.example.uberreviewservice.dtos;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseReviewDto {

    private Long reviewId;

    private String content;

    private Double rating;

    private Long bookingId;

    private Date createdAt;

    private Date updatedAt;
}
