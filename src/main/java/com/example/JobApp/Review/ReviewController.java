package com.example.JobApp.Review;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/companies/{companyId}/reviews")
public class ReviewController {
    private ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }
    @GetMapping
    public ResponseEntity<List<Review>> getAllReviews(@PathVariable Long companyId){
        return new ResponseEntity<>(reviewService.getAllReviews(companyId), HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<String> createReview(@RequestBody Review review,@PathVariable Long companyId){
        boolean isCreate=reviewService.createReview(review,companyId);
       if(isCreate) return new ResponseEntity<>("review created",HttpStatus.OK);
       else  return new ResponseEntity<>("review not created",HttpStatus.NOT_FOUND);
    }
    @GetMapping("/{reviewId}")
    public ResponseEntity<Review> getReviewById(@PathVariable Long reviewId,@PathVariable Long companyId){
        return new ResponseEntity<>(reviewService.getReviewById(companyId,reviewId),HttpStatus.OK);
    }
    @PutMapping("/{reviewId}")
    public ResponseEntity<String> updateReview(@PathVariable Long companyId,@PathVariable Long reviewId,
                                               @RequestBody Review review){
        boolean isupdated=reviewService.updateReview(companyId,reviewId,review);
        if (isupdated)return new ResponseEntity<>("review updated",HttpStatus.OK);
        return new ResponseEntity<>("review not found",HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/{reviewId}")
    public ResponseEntity<String> deleteReview(@PathVariable Long reviewId,@PathVariable Long companyId){
        boolean isdeleted=reviewService.deleteReview(companyId,reviewId);
       if(isdeleted) return  new ResponseEntity<>("review deleted",HttpStatus.OK);
        return new ResponseEntity<>(" not found and not deleted",HttpStatus.NOT_FOUND);
    }
}
