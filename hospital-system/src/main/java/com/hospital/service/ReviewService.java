package com.hospital.service;

import com.hospital.dto.ReviewRequest;
import com.hospital.model.Hospital;
import com.hospital.model.Review;
import com.hospital.model.User;
import com.hospital.repository.HospitalRepository;
import com.hospital.repository.ReviewRepository;
import com.hospital.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final HospitalRepository hospitalRepository;

    public ReviewService(ReviewRepository reviewRepository,
                         UserRepository userRepository,
                         HospitalRepository hospitalRepository) {
        this.reviewRepository = reviewRepository;
        this.userRepository = userRepository;
        this.hospitalRepository = hospitalRepository;
    }

    public Review addReview(ReviewRequest request) {
        User patient = userRepository
                .findById(request.getPatientId())
                .orElseThrow(() ->
                    new RuntimeException("Patient not found"));

        Hospital hospital = hospitalRepository
                .findById(request.getHospitalId())
                .orElseThrow(() ->
                    new RuntimeException("Hospital not found"));

        Review review = new Review();
        review.setPatient(patient);
        review.setHospital(hospital);
        review.setRating(request.getRating());
        review.setComment(request.getComment());

        Review saved = reviewRepository.save(review);

        // Update hospital patient rating automatically
        Double avgRating = reviewRepository
            .findAverageRatingByHospitalId(request.getHospitalId());
        if (avgRating != null) {
            hospital.setPatientRating(avgRating);
            hospitalRepository.save(hospital);
        }

        return saved;
    }

    public List<Review> getReviewsByHospital(Long hospitalId) {
        return reviewRepository.findByHospitalHospitalId(hospitalId);
    }

    public Double getAverageRating(Long hospitalId) {
        return reviewRepository
            .findAverageRatingByHospitalId(hospitalId);
    }
}