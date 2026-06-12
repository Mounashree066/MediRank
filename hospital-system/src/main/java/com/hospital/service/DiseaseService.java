package com.hospital.service;

import com.hospital.model.Disease;
import com.hospital.repository.DiseaseRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DiseaseService {

    private final DiseaseRepository diseaseRepository;

    public DiseaseService(DiseaseRepository diseaseRepository) {
        this.diseaseRepository = diseaseRepository;
    }

    public Disease addDisease(String diseaseName) {
        if (diseaseRepository.existsByDiseaseNameIgnoreCase(diseaseName)) {
            throw new RuntimeException("Disease already exists!");
        }
        Disease disease = new Disease();
        disease.setDiseaseName(diseaseName);
        return diseaseRepository.save(disease);
    }

    public List<Disease> getAllDiseases() {
        return diseaseRepository.findAll();
    }

    public void deleteDisease(Long id) {
        diseaseRepository.deleteById(id);
    }
}