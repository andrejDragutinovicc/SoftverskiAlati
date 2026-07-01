package com.prodaja.dto.impl;

import com.prodaja.dto.Dto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;
import java.time.LocalDate;

public class RacunDto implements Dto {

    private Long id;

    @NotNull(message = "Datum racuna je obavezan")
    @PastOrPresent(message = "Datum racuna ne moze biti u buducnosti")
    private LocalDate datum;

    @PositiveOrZero(message = "Ukupan iznos ne sme biti negativan")
    private Double ukupanIznos;

    @NotNull(message = "Prodavac je obavezan")
    private Long prodavacId;

    @NotNull(message = "Kupac je obavezan")
    private Long kupacId;

    public RacunDto() {
    }

    public RacunDto(Long id, LocalDate datum, Double ukupanIznos, Long prodavacId, Long kupacId) {
        this.id = id;
        this.datum = datum;
        this.ukupanIznos = ukupanIznos;
        this.prodavacId = prodavacId;
        this.kupacId = kupacId;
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

    public Double getUkupanIznos() {
        return ukupanIznos;
    }

    public void setUkupanIznos(Double ukupanIznos) {
        this.ukupanIznos = ukupanIznos;
    }

    public Long getProdavacId() {
        return prodavacId;
    }

    public void setProdavacId(Long prodavacId) {
        this.prodavacId = prodavacId;
    }

    public Long getKupacId() {
        return kupacId;
    }

    public void setKupacId(Long kupacId) {
        this.kupacId = kupacId;
    }
}
