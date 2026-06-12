package com.hospital.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "doctors")
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long doctorId;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hospital_id", nullable = false)
    private Hospital hospital;

    @Column(nullable = false, length = 100)
    private String name;

    private String specialization;
    private String qualification;
    private Integer experience = 0;
    private Double rating = 0.0;

    public Doctor() {}

    public Long getDoctorId() { return doctorId; }
    public Hospital getHospital() { return hospital; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public String getQualification() { return qualification; }
    public Integer getExperience() { return experience; }
    public Double getRating() { return rating; }

    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }
    public void setHospital(Hospital hospital) { this.hospital = hospital; }
    public void setName(String name) { this.name = name; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public void setQualification(String qualification) { this.qualification = qualification; }
    public void setExperience(Integer experience) { this.experience = experience; }
    public void setRating(Double rating) { this.rating = rating; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long doctorId;
        private Hospital hospital;
        private String name;
        private String specialization;
        private String qualification;
        private Integer experience = 0;
        private Double rating = 0.0;

        public Builder doctorId(Long doctorId) { this.doctorId = doctorId; return this; }
        public Builder hospital(Hospital hospital) { this.hospital = hospital; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder specialization(String s) { this.specialization = s; return this; }
        public Builder qualification(String q) { this.qualification = q; return this; }
        public Builder experience(Integer e) { this.experience = e; return this; }
        public Builder rating(Double r) { this.rating = r; return this; }

        public Doctor build() {
            Doctor d = new Doctor();
            d.doctorId = this.doctorId;
            d.hospital = this.hospital;
            d.name = this.name;
            d.specialization = this.specialization;
            d.qualification = this.qualification;
            d.experience = this.experience;
            d.rating = this.rating;
            return d;
        }
    }
}