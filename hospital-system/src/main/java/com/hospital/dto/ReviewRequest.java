package com.hospital.dto;

public class ReviewRequest {
    private Long patientId;
    private Long hospitalId;
    private Double rating;
    private String comment;

    public ReviewRequest() {}

    public Long getPatientId() { return patientId; }
    public Long getHospitalId() { return hospitalId; }
    public Double getRating() { return rating; }
    public String getComment() { return comment; }

    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public void setHospitalId(Long hospitalId) { this.hospitalId = hospitalId; }
    public void setRating(Double rating) { this.rating = rating; }
    public void setComment(String comment) { this.comment = comment; }
}