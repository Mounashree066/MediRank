package com.hospital.dto;

public class BedRequest {
    private Long hospitalId;
    private Integer generalBeds;
    private Integer icuBeds;
    private Integer emergencyBeds;
    private Integer ventilators;

    public BedRequest() {}

    public Long getHospitalId() { return hospitalId; }
    public Integer getGeneralBeds() { return generalBeds; }
    public Integer getIcuBeds() { return icuBeds; }
    public Integer getEmergencyBeds() { return emergencyBeds; }
    public Integer getVentilators() { return ventilators; }

    public void setHospitalId(Long hospitalId) { this.hospitalId = hospitalId; }
    public void setGeneralBeds(Integer generalBeds) { this.generalBeds = generalBeds; }
    public void setIcuBeds(Integer icuBeds) { this.icuBeds = icuBeds; }
    public void setEmergencyBeds(Integer emergencyBeds) { this.emergencyBeds = emergencyBeds; }
    public void setVentilators(Integer ventilators) { this.ventilators = ventilators; }
}