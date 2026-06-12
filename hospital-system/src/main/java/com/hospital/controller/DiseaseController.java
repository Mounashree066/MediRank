package com.hospital.controller;

import com.hospital.model.Disease;
import com.hospital.service.DiseaseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/diseases")
@CrossOrigin(origins = "*")
public class DiseaseController {

    private final DiseaseService diseaseService;

    public DiseaseController(DiseaseService diseaseService) {
        this.diseaseService = diseaseService;
    }

    @PostMapping("/add")
    public ResponseEntity<Disease> addDisease(
            @RequestParam String diseaseName) {
        return ResponseEntity.ok(diseaseService.addDisease(diseaseName));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Disease>> getAllDiseases() {
        return ResponseEntity.ok(diseaseService.getAllDiseases());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteDisease(@PathVariable Long id) {
        diseaseService.deleteDisease(id);
        return ResponseEntity.ok("Disease deleted successfully");
    }
}
