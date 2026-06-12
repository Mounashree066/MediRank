package com.hospital.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.LocalDateTime;

@Entity
@Table(name = "reviews")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reviewId;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private User patient;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hospital_id", nullable = false)
    private Hospital hospital;

    @Column(nullable = false)
    private Double rating;

    @Column(columnDefinition = "TEXT")
    private String comment;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() { this.createdAt = LocalDateTime.now(); }

    public Review() {}

    public Long getReviewId() { return reviewId; }
    public User getPatient() { return patient; }
    public Hospital getHospital() { return hospital; }
    public Double getRating() { return rating; }
    public String getComment() { return comment; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setReviewId(Long reviewId) { this.reviewId = reviewId; }
    public void setPatient(User patient) { this.patient = patient; }
    public void setHospital(Hospital hospital) { this.hospital = hospital; }
    public void setRating(Double rating) { this.rating = rating; }
    public void setComment(String comment) { this.comment = comment; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long reviewId;
        private User patient;
        private Hospital hospital;
        private Double rating;
        private String comment;

        public Builder reviewId(Long id) { this.reviewId = id; return this; }
        public Builder patient(User p) { this.patient = p; return this; }
        public Builder hospital(Hospital h) { this.hospital = h; return this; }
        public Builder rating(Double r) { this.rating = r; return this; }
        public Builder comment(String c) { this.comment = c; return this; }

        public Review build() {
            Review r = new Review();
            r.reviewId = this.reviewId;
            r.patient = this.patient;
            r.hospital = this.hospital;
            r.rating = this.rating;
            r.comment = this.comment;
            return r;
        }
    }
}