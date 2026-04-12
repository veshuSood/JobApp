package com.example.reviewMS.Review;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

public class ReviewController {
    private ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }
    @GetMapping("/reviews")
    public ResponseEntity<List<Review>> getAllReviews(@RequestParam Long companyId){
        return new ResponseEntity<>(reviewService.getAllReviews(companyId), HttpStatus.OK);
    }
    @PostMapping("/reviews")
    public ResponseEntity<String> createReview(@RequestBody Review review,@RequestParam Long companyId){
        boolean isCreate=reviewService.createReview(review,companyId);
       if(isCreate) return new ResponseEntity<>("review created",HttpStatus.OK);
       else  return new ResponseEntity<>("review not created",HttpStatus.NOT_FOUND);
    }
    @GetMapping("/reviews/{reviewId}")
    public ResponseEntity<Review> getReviewById(@PathVariable Long reviewId){
        return new ResponseEntity<>(reviewService.getReviewById(reviewId),HttpStatus.OK);
    }
    @PutMapping("/reviews/{reviewId}")
    public ResponseEntity<String> updateReview(@PathVariable Long reviewId,
                                               @RequestBody Review review){
        boolean isupdated=reviewService.updateReview(reviewId,review);
        if (isupdated)return new ResponseEntity<>("review updated",HttpStatus.OK);
        return new ResponseEntity<>("review not found",HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/reviews/{reviewId}")
    public ResponseEntity<String> deleteReview(@PathVariable Long reviewId){
        boolean isdeleted=reviewService.deleteReview(reviewId);
       if(isdeleted) return  new ResponseEntity<>("review deleted",HttpStatus.OK);
        return new ResponseEntity<>(" not found and not deleted",HttpStatus.NOT_FOUND);
    }
}
