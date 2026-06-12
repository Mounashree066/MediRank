package com.hospital.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity
@Table(name = "beds")
public class Bed {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bedId;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hospital_id", nullable = false, unique = true)
    private Hospital hospital;

    private Integer generalBeds = 0;
    private Integer icuBeds = 0;
    private Integer emergencyBeds = 0;
    private Integer ventilators = 0;

    public Bed() {}

    public Long getBedId() { return bedId; }
    public Hospital getHospital() { return hospital; }
    public Integer getGeneralBeds() { return generalBeds; }
    public Integer getIcuBeds() { return icuBeds; }
    public Integer getEmergencyBeds() { return emergencyBeds; }
    public Integer getVentilators() { return ventilators; }

    public void setBedId(Long bedId) { this.bedId = bedId; }
    public void setHospital(Hospital hospital) { this.hospital = hospital; }
    public void setGeneralBeds(Integer generalBeds) { this.generalBeds = generalBeds; }
    public void setIcuBeds(Integer icuBeds) { this.icuBeds = icuBeds; }
    public void setEmergencyBeds(Integer emergencyBeds) { this.emergencyBeds = emergencyBeds; }
    public void setVentilators(Integer ventilators) { this.ventilators = ventilators; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long bedId;
        private Hospital hospital;
        private Integer generalBeds = 0;
        private Integer icuBeds = 0;
        private Integer emergencyBeds = 0;
        private Integer ventilators = 0;

        public Builder bedId(Long id) { this.bedId = id; return this; }
        public Builder hospital(Hospital h) { this.hospital = h; return this; }
        public Builder generalBeds(Integer g) { this.generalBeds = g; return this; }
        public Builder icuBeds(Integer i) { this.icuBeds = i; return this; }
        public Builder emergencyBeds(Integer e) { this.emergencyBeds = e; return this; }
        public Builder ventilators(Integer v) { this.ventilators = v; return this; }

        public Bed build() {
            Bed b = new Bed();
            b.bedId = this.bedId;
            b.hospital = this.hospital;
            b.generalBeds = this.generalBeds;
            b.icuBeds = this.icuBeds;
            b.emergencyBeds = this.emergencyBeds;
            b.ventilators = this.ventilators;
            return b;
        }
    }
}