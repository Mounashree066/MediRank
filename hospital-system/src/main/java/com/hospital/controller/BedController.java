package com.hospital.controller;

import com.hospital.dto.BedRequest;
import com.hospital.model.Bed;
import com.hospital.service.BedService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/beds")
@CrossOrigin(origins = "*")
public class BedController {

    private final BedService bedService;

    public BedController(BedService bedService) {
        this.bedService = bedService;
    }

    @PostMapping("/update")
    public ResponseEntity<Bed> updateBeds(
            @RequestBody BedRequest request) {
        return ResponseEntity.ok(bedService.updateBeds(request));
    }

    @GetMapping("/hospital/{hospitalId}")
    public ResponseEntity<Bed> getBedsByHospital(
            @PathVariable Long hospitalId) {
        return ResponseEntity.ok(
            bedService.getBedsByHospital(hospitalId));
    }
}
