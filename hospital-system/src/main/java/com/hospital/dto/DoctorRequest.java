package com.hospital.dto;

public class DoctorRequest {
    private Long hospitalId;
    private String name;
    private String specialization;
    private String qualification;
    private Integer experience;
    private Double rating;

    public DoctorRequest() {}

    public Long getHospitalId() { return hospitalId; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public String getQualification() { return qualification; }
    public Integer getExperience() { return experience; }
    public Double getRating() { return rating; }

    public void setHospitalId(Long hospitalId) { this.hospitalId = hospitalId; }
    public void setName(String name) { this.name = name; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public void setQualification(String qualification) { this.qualification = qualification; }
    public void setExperience(Integer experience) { this.experience = experience; }
    public void setRating(Double rating) { this.rating = rating; }
}
