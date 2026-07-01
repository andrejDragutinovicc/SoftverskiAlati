package com.prodaja.dto.impl;

import com.prodaja.dto.Dto;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class PiceDto implements Dto {

    private Long id;

    @NotBlank(message = "Naziv pica je obavezan")
    @Size(max = 100, message = "Naziv pica moze imati najvise 100 karaktera")
    private String naziv;

    @NotNull(message = "Cena pica je obavezna")
    @PositiveOrZero(message = "Cena pica ne sme biti negativna")
    private Double cenaPice;

    @FutureOrPresent(message = "Rok trajanja ne moze biti u proslosti")
    private LocalDate rokTrajanja;

    public PiceDto() {
    }

    public PiceDto(Long id, String naziv, Double cenaPice, LocalDate rokTrajanja) {
        this.id = id;
        this.naziv = naziv;
        this.cenaPice = cenaPice;
        this.rokTrajanja = rokTrajanja;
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
