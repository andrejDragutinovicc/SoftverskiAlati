package com.prodaja.entity.impl;

import com.prodaja.entity.MyEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "pice")
public class Pice implements MyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String naziv;

    @Column(nullable = false)
    private Double cenaPice;

    private LocalDate rokTrajanja;

    public Pice() {
    }

    public Pice(Long id, String naziv, Double cenaPice, LocalDate rokTrajanja) {
        this.id = id;
        this.naziv = naziv;
        this.cenaPice = cenaPice;
        this.rokTrajanja = rokTrajanja;
    }

    public Pice(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public Double getCenaPice() {
        return cenaPice;
    }

    public void setCenaPice(Double cenaPice) {
        this.cenaPice = cenaPice;
    }

    public LocalDate getRokTrajanja() {
        return rokTrajanja;
    }

    public void setRokTrajanja(LocalDate rokTrajanja) {
        this.rokTrajanja = rokTrajanja;
    }
}
