package com.hospital.controller;

import com.hospital.dto.AppointmentRequest;
import com.hospital.model.Appointment;
import com.hospital.service.AppointmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping("/book")
    public ResponseEntity<Appointment> bookAppointment(
            @RequestBody AppointmentRequest request) {
        return ResponseEntity.ok(
            appointmentService.bookAppointment(request));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Appointment>> getByPatient(
            @PathVariable Long patientId) {
        return ResponseEntity.ok(
            appointmentService.getAppointmentsByPatient(patientId));
    }

    @GetMapping("/hospital/{hospitalId}")
    public ResponseEntity<List<Appointment>> getByHospital(
            @PathVariable Long hospitalId) {
        return ResponseEntity.ok(
            appointmentService.getAppointmentsByHospital(hospitalId));
    }

    @PutMapping("/status/{id}")
    public ResponseEntity<Appointment> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return ResponseEntity.ok(
            appointmentService.updateStatus(id, status));
    }

    @PutMapping("/cancel/{id}")
    public ResponseEntity<String> cancelAppointment(
            @PathVariable Long id) {
        appointmentService.cancelAppointment(id);
        return ResponseEntity.ok("Appointment cancelled");
    }
}
