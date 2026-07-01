package com.prodaja.dto.impl;

import com.prodaja.dto.Dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class GradDto implements Dto {

    private Long id;

    @NotBlank(message = "Naziv grada je obavezan")
    @Size(max = 100, message = "Naziv grada moze imati najvise 100 karaktera")
    private String naziv;

    public GradDto() {
    }

    public GradDto(Long id, String naziv) {
        this.id = id;
        this.naziv = naziv;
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
}
