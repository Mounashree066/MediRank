package com.hospital.repository;

import com.hospital.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReviewRepository
        extends JpaRepository<Review, Long> {

    List<Review> findByHospitalHospitalId(Long hospitalId);
    List<Review> findByPatientUserId(Long patientId);

    @Query("SELECT AVG(r.rating) FROM Review r " +
           "WHERE r.hospital.hospitalId = :hospitalId")
    Double findAverageRatingByHospitalId(
            @Param("hospitalId") Long hospitalId);
}