package com.example.uberreviewservice.controller;

import com.example.uberprojectentityservice.models.Review;
import com.example.uberreviewservice.adapters.CreateReviewDtoToReviewAdapterImple;
import com.example.uberreviewservice.adapters.ReviewToResponseReviewDtoImple;
import com.example.uberreviewservice.dtos.CreateReviewDto;
import com.example.uberreviewservice.dtos.ResponseReviewDto;
import com.example.uberreviewservice.services.ReviewService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/reviews")
public class ReviewController{

    private  ReviewService reviewService;
    private final CreateReviewDtoToReviewAdapterImple createReviewDtoToReviewAdapterImple;
    private final ReviewToResponseReviewDtoImple reviewToResponseReviewDtoImple;

    public ReviewController(ReviewService reviewService,
                            CreateReviewDtoToReviewAdapterImple createReviewDtoToReviewAdapterImple,
                            ReviewToResponseReviewDtoImple reviewToResponseReviewDtoImple) {
        this.reviewService = reviewService;
        this.createReviewDtoToReviewAdapterImple = createReviewDtoToReviewAdapterImple;
        this.reviewToResponseReviewDtoImple = reviewToResponseReviewDtoImple;
    }


    @PostMapping("/")
    public ResponseEntity<?> createReview(@Valid @RequestBody CreateReviewDto createReviewDto){
        Review review = reviewService.createReview(
                createReviewDtoToReviewAdapterImple.createReviewDtoToReview(createReviewDto));
        ResponseReviewDto result = reviewToResponseReviewDtoImple.convertReviewToResponseReviewDto(review);
        if(review == null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid arguments");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @GetMapping("/")
    public ResponseEntity<List<Review>> getReviews(){
        List<Review> reviews = reviewService.getAllReviews();
        if(reviews == null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        return ResponseEntity.status(HttpStatus.OK).body(reviews);
    }

    // this is the path params example
    @GetMapping("/{reviewId}")
    public ResponseEntity<ResponseReviewDto> findReviewById(@PathVariable Long reviewId){
        Optional<Review> review = reviewService.findReviewById(reviewId);
        ResponseReviewDto result = reviewToResponseReviewDtoImple.convertReviewToResponseReviewDto(review.get());
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @PatchMapping("/{reviewId}")
    public ResponseEntity<Optional<Review>> updateReview(@PathVariable Long reviewId, @RequestBody Review review){
        Optional<Review> review1 = Optional.ofNullable(reviewService.updateReview(reviewId, review));
        return ResponseEntity.status(HttpStatus.OK).body(review1);
    }

//    @DeleteMapping("/{reviewId}")
//    public ResponseEntity<?> deleteReviewById(@PathVariable Long id) {
//        Boolean result = reviewService.deleteReviewById(id);
//        if(result == false){
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not able to delete the review");
//        }
//        return ResponseEntity.status(HttpStatus.OK).body("Review deleted successfully.");
//    }


}