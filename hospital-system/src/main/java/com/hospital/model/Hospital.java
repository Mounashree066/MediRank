package com.hospital.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "hospitals")
public class Hospital {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long hospitalId;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false, length = 100)
    private String state;

    @Column(nullable = false, length = 100)
    private String city;

    @Column(columnDefinition = "TEXT")
    private String address;

    private String contact;
    private String website;
    private String specialization;

    private Double successRate = 0.0;
    private Double doctorRating = 0.0;
    private Double patientRating = 0.0;
    private Double infrastructureScore = 0.0;
    private Double costEfficiency = 0.0;
    private Double rankScore = 0.0;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    @JsonIgnore
    @OneToMany(mappedBy = "hospital",
               cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Doctor> doctors;

    @JsonIgnore
    @OneToOne(mappedBy = "hospital", cascade = CascadeType.ALL)
    private Bed beds;

    @JsonIgnore
    @OneToMany(mappedBy = "hospital",
               cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Review> reviews;

    @JsonIgnore
    @ManyToMany
    @JoinTable(
        name = "hospital_diseases",
        joinColumns = @JoinColumn(name = "hospital_id"),
        inverseJoinColumns = @JoinColumn(name = "disease_id")
    )
    private List<Disease> diseases;

    @PrePersist
    public void prePersist() { this.createdAt = LocalDateTime.now(); }

    public Hospital() {}

    // Getters
    public Long getHospitalId() { return hospitalId; }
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
    public Double getRankScore() { return rankScore; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<Doctor> getDoctors() { return doctors; }
    public Bed getBeds() { return beds; }
    public List<Review> getReviews() { return reviews; }
    public List<Disease> getDiseases() { return diseases; }

    // Setters
    public void setHospitalId(Long hospitalId) { this.hospitalId = hospitalId; }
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
    public void setRankScore(Double rankScore) { this.rankScore = rankScore; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setDoctors(List<Doctor> doctors) { this.doctors = doctors; }
    public void setBeds(Bed beds) { this.beds = beds; }
    public void setReviews(List<Review> reviews) { this.reviews = reviews; }
    public void setDiseases(List<Disease> diseases) { this.diseases = diseases; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long hospitalId;
        private String name;
        private String state;
        private String city;
        private String address;
        private String contact;
        private String website;
        private String specialization;
        private Double successRate = 0.0;
        private Double doctorRating = 0.0;
        private Double patientRating = 0.0;
        private Double infrastructureScore = 0.0;
        private Double costEfficiency = 0.0;
        private Double rankScore = 0.0;

        public Builder hospitalId(Long id) { this.hospitalId = id; return this; }
        public Builder name(String n) { this.name = n; return this; }
        public Builder state(String s) { this.state = s; return this; }
        public Builder city(String c) { this.city = c; return this; }
        public Builder address(String a) { this.address = a; return this; }
        public Builder contact(String c) { this.contact = c; return this; }
        public Builder website(String w) { this.website = w; return this; }
        public Builder specialization(String s) { this.specialization = s; return this; }
        public Builder successRate(Double v) { this.successRate = v; return this; }
        public Builder doctorRating(Double v) { this.doctorRating = v; return this; }
        public Builder patientRating(Double v) { this.patientRating = v; return this; }
        public Builder infrastructureScore(Double v) { this.infrastructureScore = v; return this; }
        public Builder costEfficiency(Double v) { this.costEfficiency = v; return this; }
        public Builder rankScore(Double v) { this.rankScore = v; return this; }

        public Hospital build() {
            Hospital h = new Hospital();
            h.hospitalId = this.hospitalId;
            h.name = this.name;
            h.state = this.state;
            h.city = this.city;
            h.address = this.address;
            h.contact = this.contact;
            h.website = this.website;
            h.specialization = this.specialization;
            h.successRate = this.successRate;
            h.doctorRating = this.doctorRating;
            h.patientRating = this.patientRating;
            h.infrastructureScore = this.infrastructureScore;
            h.costEfficiency = this.costEfficiency;
            h.rankScore = this.rankScore;
            return h;
        }
    }
}
