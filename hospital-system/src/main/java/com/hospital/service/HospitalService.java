package com.hospital.service;

import com.hospital.dto.HospitalRequest;
import com.hospital.model.Hospital;
import com.hospital.repository.HospitalRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HospitalService {

    private final HospitalRepository hospitalRepository;

    public HospitalService(HospitalRepository hospitalRepository) {
        this.hospitalRepository = hospitalRepository;
    }

    // Add hospital
    public Hospital addHospital(HospitalRequest request) {
        Hospital hospital = new Hospital();
        hospital.setName(request.getName());
        hospital.setState(request.getState());
        hospital.setCity(request.getCity());
        hospital.setAddress(request.getAddress());
        hospital.setContact(request.getContact());
        hospital.setWebsite(request.getWebsite());
        hospital.setSpecialization(request.getSpecialization());
        hospital.setSuccessRate(
            request.getSuccessRate() != null ? request.getSuccessRate() : 0.0);
        hospital.setDoctorRating(
            request.getDoctorRating() != null ? request.getDoctorRating() : 0.0);
        hospital.setPatientRating(
            request.getPatientRating() != null ? request.getPatientRating() : 0.0);
        hospital.setInfrastructureScore(
            request.getInfrastructureScore() != null ? request.getInfrastructureScore() : 0.0);
        hospital.setCostEfficiency(
            request.getCostEfficiency() != null ? request.getCostEfficiency() : 0.0);

        // Calculate rank score
        hospital.setRankScore(calculateRankScore(hospital));

        return hospitalRepository.save(hospital);
    }

    // Get all hospitals
    public List<Hospital> getAllHospitals() {
        return hospitalRepository.findAll();
    }

    // Get hospital by id
    public Hospital getHospitalById(Long id) {
        return hospitalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hospital not found"));
    }

    // Update hospital
    public Hospital updateHospital(Long id, HospitalRequest request) {
        Hospital hospital = getHospitalById(id);
        hospital.setName(request.getName());
        hospital.setState(request.getState());
        hospital.setCity(request.getCity());
        hospital.setAddress(request.getAddress());
        hospital.setContact(request.getContact());
        hospital.setWebsite(request.getWebsite());
        hospital.setSpecialization(request.getSpecialization());
        if (request.getSuccessRate() != null)
            hospital.setSuccessRate(request.getSuccessRate());
        if (request.getDoctorRating() != null)
            hospital.setDoctorRating(request.getDoctorRating());
        if (request.getPatientRating() != null)
            hospital.setPatientRating(request.getPatientRating());
        if (request.getInfrastructureScore() != null)
            hospital.setInfrastructureScore(request.getInfrastructureScore());
        if (request.getCostEfficiency() != null)
            hospital.setCostEfficiency(request.getCostEfficiency());
        hospital.setRankScore(calculateRankScore(hospital));
        return hospitalRepository.save(hospital);
    }

    // Delete hospital
    public void deleteHospital(Long id) {
        hospitalRepository.deleteById(id);
    }

    public List<Hospital> searchHospitals(String district, String disease) {
        if (disease != null && !disease.isEmpty()) {
            List<Hospital> result = hospitalRepository
                .findByCityAndDisease(district, disease);
            if (!result.isEmpty()) return result;
            return hospitalRepository.findByStateAndDisease(district, disease);
        }
        List<Hospital> byCity = hospitalRepository
            .findByCityIgnoreCase(district);
        if (!byCity.isEmpty()) return byCity;
        return hospitalRepository.findByStateIgnoreCase(district);
    }

    // Get ranked hospitals
    public List<Hospital> getRankedHospitals() {
        return hospitalRepository.findAllRanked();
    }

    // Ranking formula
    public double calculateRankScore(Hospital h) {
        return (h.getSuccessRate() * 0.40)
             + (h.getPatientRating() * 0.25)
             + (h.getDoctorRating() * 0.20)
             + (h.getInfrastructureScore() * 0.10)
             + (h.getCostEfficiency() * 0.05);
    }
}
