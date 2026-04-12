package com.example.reviewMS.Review.impl;


import com.example.reviewMS.Review.Review;
import com.example.reviewMS.Review.ReviewRepository;
import com.example.reviewMS.Review.ReviewService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {
    private ReviewRepository reviewRepository;


    public ReviewServiceImpl(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;

    }

    @Override
    public List<Review> getAllReviews(Long companyId) {
        List<Review>reviews=reviewRepository.findByCompanyId(companyId);
        return reviews;
    }

    @Override
    public boolean createReview(Review review,Long companyId) {

        if(companyId!=null&& review!=null){
            review.setCompanyId(companyId);
             reviewRepository.save(review);
             return true;
        }
        return false;

    }

    @Override
    public Review getReviewById( Long reviewId) {
        return reviewRepository.findById(reviewId).orElse(null);

    }

    @Override
    public boolean updateReview( Long reviewId, Review updatedreview) {
        Review review=reviewRepository.findById(reviewId).orElse(null);
        if(reviewId!=null){
            review.setTitle(updatedreview.getTitle());
            review.setDescription(updatedreview.getDescription());
            review.setRating(updatedreview.getRating());
            review.setCompanyId(updatedreview.getCompanyId());
            reviewRepository.save(updatedreview);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteReview( Long reviewId) {
        Review review=reviewRepository.findById(reviewId).orElse(null);
        if(review!=null ){
            reviewRepository.deleteById(reviewId);
            return true;
        }
        return false;
    }
}
