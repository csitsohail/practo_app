package com.practo.service;
import com.practo.entity.Doctor;
import com.practo.entity.Patient;
import com.practo.entity.Review;
import com.practo.exceptionpackage.ResourceNotFound;
import com.practo.payload.ReviewDto;
import com.practo.repository.DoctorRepository;
import com.practo.repository.PatientRepository;
import com.practo.repository.ReviewRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ReviewServiceImpl implements ReviewService{



    private ReviewRepository reviewRepository;
    private ModelMapper modelMapper;
    private DoctorRepository doctorRepository;
    private PatientRepository patientRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository, ModelMapper modelMapper, DoctorRepository doctorRepository, PatientRepository patientRepository) {
        this.reviewRepository = reviewRepository;
        this.modelMapper = modelMapper;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    public ReviewDto createReview(ReviewDto reviewDto) {
        Doctor doctor = doctorRepository.findById(reviewDto.getDoctorId())
                .orElseThrow(() -> new ResourceNotFound("Doctor not registered with this Id: "+ reviewDto.getDoctorId()));
        Patient patient = patientRepository.findById(reviewDto.getPatientId())
                .orElseThrow(() -> new ResourceNotFound("patient not found with this id: " + reviewDto.getPatientId()));


        if (doctor != null || patient != null) {
            String reviewId = UUID.randomUUID().toString();
            Review review = mapToEntity(reviewDto);
            review.setReviewId(reviewId);
            Review saved = reviewRepository.save(review);
            return mapToDto(saved);
        }
             return null;
    }
    @Override
    public Review mapToEntity(ReviewDto reviewDto) {
        Review review = modelMapper.map(reviewDto, Review.class);
        return review;
    }

    @Override
    public ReviewDto mapToDto(Review review) {
        ReviewDto reviewDto= modelMapper.map(review, ReviewDto.class);
        return reviewDto;
    }

    public List<Review>getReviewByDoctorId(String doctorId){
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFound("doc not registered with this id" + doctorId));
        List<Review> reviews = reviewRepository.findByDoctorId(doctorId);
        return reviews;
    }

}
