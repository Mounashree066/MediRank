package com.hospital.controller;

import com.hospital.dto.ReviewRequest;
import com.hospital.model.Review;
import com.hospital.service.ReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "*")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping("/add")
    public ResponseEntity<Review> addReview(
            @RequestBody ReviewRequest request) {
        return ResponseEntity.ok(reviewService.addReview(request));
    }

    @GetMapping("/hospital/{hospitalId}")
    public ResponseEntity<List<Review>> getReviewsByHospital(
            @PathVariable Long hospitalId) {
        return ResponseEntity.ok(
            reviewService.getReviewsByHospital(hospitalId));
    }

    @GetMapping("/rating/{hospitalId}")
    public ResponseEntity<Double> getAverageRating(
            @PathVariable Long hospitalId) {
        return ResponseEntity.ok(
            reviewService.getAverageRating(hospitalId));
    }
}
