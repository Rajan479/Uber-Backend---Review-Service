package com.example.uberreviewservice.adapters;

import com.example.uberprojectentityservice.models.Booking;
import com.example.uberprojectentityservice.models.Review;
import com.example.uberreviewservice.dtos.CreateReviewDto;
import com.example.uberreviewservice.repositories.BookingRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class CreateReviewDtoToReviewAdapterImple  implements CreateReviewDtoToReviewAdapter{

    private final BookingRepository bookingRepository;

    public CreateReviewDtoToReviewAdapterImple(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Override
    public Review createReviewDtoToReview(CreateReviewDto createReviewDto) {
        Optional<Booking> booking = bookingRepository.findById(createReviewDto.getBookingId());
        if(booking.isEmpty()) {
            return null;
        }

        Review review = Review.builder()
                .content(createReviewDto.getContent())
                .rating(createReviewDto.getRating())
                .booking(booking.get())
                .build();

        return review;
    }
}
