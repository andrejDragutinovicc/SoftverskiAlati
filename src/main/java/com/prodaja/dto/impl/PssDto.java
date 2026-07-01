package com.prodaja.dto.impl;

import com.prodaja.dto.Dto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import java.time.LocalDate;

public class PssDto implements Dto {

    private Long id;

    @NotNull(message = "Datum sticanja je obavezan")
    @PastOrPresent(message = "Datum sticanja ne moze biti u buducnosti")
    private LocalDate datum;

    @NotNull(message = "Prodavac je obavezan")
    private Long prodavacId;

    @NotNull(message = "Strucna sprema je obavezna")
    private Long strucnaSpremaId;

    public PssDto() {
    }

    public PssDto(Long id, LocalDate datum, Long prodavacId, Long strucnaSpremaId) {
        this.id = id;
        this.datum = datum;
        this.prodavacId = prodavacId;
        this.strucnaSpremaId = strucnaSpremaId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public Long getProdavacId() {
        return prodavacId;
    }

    public void setProdavacId(Long prodavacId) {
        this.prodavacId = prodavacId;
    }

    public Long getStrucnaSpremaId() {
        return strucnaSpremaId;
    }

    public void setStrucnaSpremaId(Long strucnaSpremaId) {
        this.strucnaSpremaId = strucnaSpremaId;
    }
}
