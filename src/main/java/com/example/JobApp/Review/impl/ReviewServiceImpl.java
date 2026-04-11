package com.example.JobApp.Review.impl;

import com.example.JobApp.Company.Company;
import com.example.JobApp.Company.CompanyService;
import com.example.JobApp.Review.Review;
import com.example.JobApp.Review.ReviewRepository;
import com.example.JobApp.Review.ReviewService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {
    private ReviewRepository reviewRepository;
    private CompanyService companyService;

    public ReviewServiceImpl(ReviewRepository reviewRepository, CompanyService companyService) {
        this.reviewRepository = reviewRepository;
        this.companyService = companyService;
    }

    @Override
    public List<Review> getAllReviews(Long companyId) {
        List<Review>reviews=reviewRepository.findByCompanyId(companyId);
        return reviews;
    }

    @Override
    public boolean createReview(Review review,Long companyId) {
        Company company=companyService.getComapanyById(companyId);
        if(company!=null){
            review.setCompany(company);
             reviewRepository.save(review);
             return true;
        }
        return false;

    }

    @Override
    public Review getReviewById(Long companyId, Long reviewId) {
        List<Review> reviews=reviewRepository.findByCompanyId(companyId);
        return reviews.stream().
                filter(review -> review.getId().equals(reviewId))
                .findFirst().orElse(null);

    }

    @Override
    public boolean updateReview(Long companyId, Long reviewId, Review updatedreview) {
        if(companyService.getComapanyById(companyId)!=null){
            updatedreview.setCompany(companyService.getComapanyById(companyId));
            updatedreview.setId(reviewId);
            reviewRepository.save(updatedreview);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteReview(Long companyId, Long reviewId) {
        if(companyService.getComapanyById(companyId)!=null && reviewRepository.existsById(reviewId)){
            Review review=reviewRepository.findById(reviewId).orElse(null);
            Company company=review.getCompany();
            company.getReviews().remove(review);
            review.setCompany(null);
            companyService.updateCompany(company,companyId);
            reviewRepository.deleteById(reviewId);
            return true;
        }
        return false;
    }
}
