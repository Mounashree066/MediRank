package com.hospital.service;

import com.hospital.dto.DoctorRequest;
import com.hospital.model.Doctor;
import com.hospital.model.Hospital;
import com.hospital.repository.DoctorRepository;
import com.hospital.repository.HospitalRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final HospitalRepository hospitalRepository;

    public DoctorService(DoctorRepository doctorRepository,
                         HospitalRepository hospitalRepository) {
        this.doctorRepository = doctorRepository;
        this.hospitalRepository = hospitalRepository;
    }

    public Doctor addDoctor(DoctorRequest request) {
        Hospital hospital = hospitalRepository
                .findById(request.getHospitalId())
                .orElseThrow(() ->
                    new RuntimeException("Hospital not found"));

        Doctor doctor = new Doctor();
        doctor.setHospital(hospital);
        doctor.setName(request.getName());
        doctor.setSpecialization(request.getSpecialization());
        doctor.setQualification(request.getQualification());
        doctor.setExperience(
            request.getExperience() != null ? request.getExperience() : 0);
        doctor.setRating(
            request.getRating() != null ? request.getRating() : 0.0);

        return doctorRepository.save(doctor);
    }

    public List<Doctor> getDoctorsByHospital(Long hospitalId) {
        return doctorRepository.findByHospitalHospitalId(hospitalId);
    }

    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Doctor not found"));
    }

    public Doctor updateDoctor(Long id, DoctorRequest request) {
        Doctor doctor = getDoctorById(id);
        doctor.setName(request.getName());
        doctor.setSpecialization(request.getSpecialization());
        doctor.setQualification(request.getQualification());
        if (request.getExperience() != null)
            doctor.setExperience(request.getExperience());
        if (request.getRating() != null)
            doctor.setRating(request.getRating());
        return doctorRepository.save(doctor);
    }

    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }
}