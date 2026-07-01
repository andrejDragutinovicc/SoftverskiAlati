package com.prodaja.dto.impl;

import com.prodaja.dto.Dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class StrucnaSpremaDto implements Dto {

    private Long id;

    @NotBlank(message = "Naziv strucne spreme je obavezan")
    @Size(max = 100, message = "Naziv strucne spreme moze imati najvise 100 karaktera")
    private String naziv;

    private String sertifikat;

    public StrucnaSpremaDto() {
    }

    public StrucnaSpremaDto(Long id, String naziv, String sertifikat) {
        this.id = id;
        this.naziv = naziv;
        this.sertifikat = sertifikat;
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

    public String getSertifikat() {
        return sertifikat;
    }

    public void setSertifikat(String sertifikat) {
        this.sertifikat = sertifikat;
    }
}
