package com.hospital.repository;

import com.hospital.model.Bed;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface BedRepository
        extends JpaRepository<Bed, Long> {

    Optional<Bed> findByHospitalHospitalId(Long hospitalId);
}