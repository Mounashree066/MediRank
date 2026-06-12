package com.hospital.dto;

public class HospitalRequest {
    private String name;
    private String state;
    private String city;
    private String address;
    private String contact;
    private String website;
    private String specialization;
    private Double successRate;
    private Double doctorRating;
    private Double patientRating;
    private Double infrastructureScore;
    private Double costEfficiency;

    public HospitalRequest() {}

    public String getName() { return name; }
    public String getState() { return state; }
    public String getCity() { return city; }
    public String getAddress() { return address; }
    public String getContact() { return contact; }
    public String getWebsite() { return website; }
    public String getSpecialization() { return specialization; }
    public Double getSuccessRate() { return successRate; }
    public Double getDoctorRating() { return doctorRating; }
    public Double getPatientRating() { return patientRating; }
    public Double getInfrastructureScore() { return infrastructureScore; }
    public Double getCostEfficiency() { return costEfficiency; }

    public void setName(String name) { this.name = name; }
    public void setState(String state) { this.state = state; }
    public void setCity(String city) { this.city = city; }
    public void setAddress(String address) { this.address = address; }
    public void setContact(String contact) { this.contact = contact; }
    public void setWebsite(String website) { this.website = website; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public void setSuccessRate(Double successRate) { this.successRate = successRate; }
    public void setDoctorRating(Double doctorRating) { this.doctorRating = doctorRating; }
    public void setPatientRating(Double patientRating) { this.patientRating = patientRating; }
    public void setInfrastructureScore(Double infrastructureScore) { this.infrastructureScore = infrastructureScore; }
    public void setCostEfficiency(Double costEfficiency) { this.costEfficiency = costEfficiency; }
}