package com.hospital.controller;

import com.hospital.dto.HospitalRequest;
import com.hospital.model.Hospital;
import com.hospital.service.HospitalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/hospitals")
@CrossOrigin(origins = "*")
public class HospitalController {

    private final HospitalService hospitalService;

    public HospitalController(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    // Add hospital - SUPER_ADMIN only
    @PostMapping("/add")
    public ResponseEntity<Hospital> addHospital(
            @RequestBody HospitalRequest request) {
        return ResponseEntity.ok(hospitalService.addHospital(request));
    }

    // Get all hospitals
    @GetMapping("/all")
    public ResponseEntity<List<Hospital>> getAllHospitals() {
        return ResponseEntity.ok(hospitalService.getAllHospitals());
    }

    // Get hospital by id
    @GetMapping("/{id}")
    public ResponseEntity<Hospital> getHospitalById(@PathVariable Long id) {
        return ResponseEntity.ok(hospitalService.getHospitalById(id));
    }

    // Update hospital
    @PutMapping("/update/{id}")
    public ResponseEntity<Hospital> updateHospital(
            @PathVariable Long id,
            @RequestBody HospitalRequest request) {
        return ResponseEntity.ok(hospitalService.updateHospital(id, request));
    }

    // Delete hospital
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteHospital(@PathVariable Long id) {
        hospitalService.deleteHospital(id);
        return ResponseEntity.ok("Hospital deleted successfully");
    }

 // Search by district (city) and disease (public)
    @GetMapping("/search")
    public ResponseEntity<List<Hospital>> searchHospitals(
            @RequestParam String state,
            @RequestParam(required = false) String disease) {
        return ResponseEntity.ok(
            hospitalService.searchHospitals(state, disease));
    }

    // Get ranked hospitals (public)
    @GetMapping("/ranked")
    public ResponseEntity<List<Hospital>> getRankedHospitals() {
        return ResponseEntity.ok(hospitalService.getRankedHospitals());
    }
}
