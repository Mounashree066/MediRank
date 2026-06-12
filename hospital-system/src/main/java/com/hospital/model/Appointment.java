package com.hospital.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "appointments")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long appointmentId;


    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private User patient;

    @JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @Column(nullable = false)
    private LocalDate appointmentDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.PENDING;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() { this.createdAt = LocalDateTime.now(); }

    public enum Status {
        PENDING, CONFIRMED, COMPLETED, CANCELLED
    }

    public Appointment() {}

    public Long getAppointmentId() { return appointmentId; }
    public User getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public LocalDate getAppointmentDate() { return appointmentDate; }
    public Status getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setAppointmentId(Long appointmentId) { this.appointmentId = appointmentId; }
    public void setPatient(User patient) { this.patient = patient; }
    public void setDoctor(Doctor doctor) { this.doctor = doctor; }
    public void setAppointmentDate(LocalDate appointmentDate) { this.appointmentDate = appointmentDate; }
    public void setStatus(Status status) { this.status = status; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long appointmentId;
        private User patient;
        private Doctor doctor;
        private LocalDate appointmentDate;
        private Status status = Status.PENDING;

        public Builder appointmentId(Long id) { this.appointmentId = id; return this; }
        public Builder patient(User p) { this.patient = p; return this; }
        public Builder doctor(Doctor d) { this.doctor = d; return this; }
        public Builder appointmentDate(LocalDate d) { this.appointmentDate = d; return this; }
        public Builder status(Status s) { this.status = s; return this; }

        public Appointment build() {
            Appointment a = new Appointment();
            a.appointmentId = this.appointmentId;
            a.patient = this.patient;
            a.doctor = this.doctor;
            a.appointmentDate = this.appointmentDate;
            a.status = this.status;
            return a;
        }
    }
}