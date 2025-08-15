package com.practo.controller;

import com.practo.entity.Doctor;
import com.practo.entity.Review;
import com.practo.payload.DoctorDTO;
import com.practo.payload.ReviewDto;
import com.practo.repository.DoctorRepository;
import com.practo.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {
    private ReviewService reviewService;
    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }
    @Autowired
    private DoctorRepository doctorRepository;

    @PostMapping
    public ResponseEntity<ReviewDto> createReview(@RequestBody ReviewDto reviewDto){
        ReviewDto dto = reviewService.createReview(reviewDto);
        return new ResponseEntity<>(dto, HttpStatus.CREATED);
    }

    @GetMapping("/{doctorId}")
    public ResponseEntity<DoctorDTO>gateReviewsById(@PathVariable String doctorId){
        Doctor doctor = doctorRepository.findById(doctorId).get();
        List<Review> reviews= reviewService.getReviewByDoctorId(doctorId);
        double totalRating=0;
        for (Review review:reviews) {
            totalRating+=review.getRating();
        }
        double averageRating=totalRating/reviews.size();
        double ratingPercentage=(averageRating/5)*100;
        DoctorDTO dto= new DoctorDTO();
        dto.setDoctorName(doctor.getDoctorName());
        dto.setHospital(doctor.getHospital());
        dto.setReviews(reviews);
        dto.setRatingPercentage(ratingPercentage);
        return new ResponseEntity<>(dto,HttpStatus.OK);
    }
}
