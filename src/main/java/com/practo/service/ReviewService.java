package com.practo.service;

import com.practo.entity.Patient;
import com.practo.entity.Review;
import com.practo.payload.PatientDto;
import com.practo.payload.ReviewDto;

import java.util.List;

public interface ReviewService {
    ReviewDto createReview(ReviewDto reviewDto);
    public Review mapToEntity(ReviewDto reviewDto);
    public ReviewDto mapToDto(Review review );
    public List<Review> getReviewByDoctorId(String doctorId);
}
