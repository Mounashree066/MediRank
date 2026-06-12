package com.hospital.repository;

import com.hospital.model.Hospital;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HospitalRepository extends JpaRepository<Hospital, Long> {

    List<Hospital> findByStateIgnoreCase(String state);

    List<Hospital> findByStateIgnoreCaseAndCityIgnoreCase(
            String state, String city);

    @Query("SELECT h FROM Hospital h WHERE " +
           "LOWER(h.state) = LOWER(:state) AND " +
           "EXISTS (SELECT d FROM h.diseases d WHERE " +
           "LOWER(d.diseaseName) = LOWER(:disease))")
    List<Hospital> findByStateAndDisease(
            @Param("state") String state,
            @Param("disease") String disease);

    @Query("SELECT h FROM Hospital h ORDER BY h.rankScore DESC")
    List<Hospital> findAllRanked();
    
    List<Hospital> findByCityIgnoreCase(String city);

    @Query("SELECT h FROM Hospital h WHERE " +
           "LOWER(h.city) = LOWER(:district) AND " +
           "EXISTS (SELECT d FROM h.diseases d WHERE " +
           "LOWER(d.diseaseName) = LOWER(:disease))")
    List<Hospital> findByCityAndDisease(
            @Param("district") String district,
            @Param("disease") String disease);
}
