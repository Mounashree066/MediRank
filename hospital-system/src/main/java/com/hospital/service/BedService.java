package com.hospital.service;

import com.hospital.dto.BedRequest;
import com.hospital.model.Bed;
import com.hospital.model.Hospital;
import com.hospital.repository.BedRepository;
import com.hospital.repository.HospitalRepository;
import org.springframework.stereotype.Service;

@Service
public class BedService {

    private final BedRepository bedRepository;
    private final HospitalRepository hospitalRepository;

    public BedService(BedRepository bedRepository,
                      HospitalRepository hospitalRepository) {
        this.bedRepository = bedRepository;
        this.hospitalRepository = hospitalRepository;
    }

    public Bed updateBeds(BedRequest request) {
        Hospital hospital = hospitalRepository
                .findById(request.getHospitalId())
                .orElseThrow(() ->
                    new RuntimeException("Hospital not found"));

        Bed bed = bedRepository
                .findByHospitalHospitalId(request.getHospitalId())
                .orElse(new Bed());

        bed.setHospital(hospital);
        if (request.getGeneralBeds() != null)
            bed.setGeneralBeds(request.getGeneralBeds());
        if (request.getIcuBeds() != null)
            bed.setIcuBeds(request.getIcuBeds());
        if (request.getEmergencyBeds() != null)
            bed.setEmergencyBeds(request.getEmergencyBeds());
        if (request.getVentilators() != null)
            bed.setVentilators(request.getVentilators());

        return bedRepository.save(bed);
    }

    public Bed getBedsByHospital(Long hospitalId) {
        return bedRepository
                .findByHospitalHospitalId(hospitalId)
                .orElseThrow(() ->
                    new RuntimeException("Bed info not found"));
    }
}