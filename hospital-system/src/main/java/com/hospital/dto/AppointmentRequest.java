package com.hospital.dto;

public class AppointmentRequest {
    private Long patientId;
    private Long doctorId;
    private String appointmentDate;

    public AppointmentRequest() {}

    public Long getPatientId() { return patientId; }
    public Long getDoctorId() { return doctorId; }
    public String getAppointmentDate() { return appointmentDate; }

    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }
    public void setAppointmentDate(String appointmentDate) { this.appointmentDate = appointmentDate; }
}