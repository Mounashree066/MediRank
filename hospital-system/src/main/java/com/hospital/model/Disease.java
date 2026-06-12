package com.hospital.model;

import jakarta.persistence.*;

@Entity
@Table(name = "diseases")
public class Disease {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long diseaseId;

    @Column(nullable = false, unique = true, length = 100)
    private String diseaseName;

    public Disease() {}

    public Disease(Long diseaseId, String diseaseName) {
        this.diseaseId = diseaseId;
        this.diseaseName = diseaseName;
    }

    public Long getDiseaseId() { return diseaseId; }
    public String getDiseaseName() { return diseaseName; }
    public void setDiseaseId(Long diseaseId) { this.diseaseId = diseaseId; }
    public void setDiseaseName(String diseaseName) { this.diseaseName = diseaseName; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long diseaseId;
        private String diseaseName;

        public Builder diseaseId(Long diseaseId) { this.diseaseId = diseaseId; return this; }
        public Builder diseaseName(String diseaseName) { this.diseaseName = diseaseName; return this; }

        public Disease build() {
            Disease d = new Disease();
            d.diseaseId = this.diseaseId;
            d.diseaseName = this.diseaseName;
            return d;
        }
    }
}