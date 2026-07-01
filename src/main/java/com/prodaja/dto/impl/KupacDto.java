package com.prodaja.dto.impl;

import com.prodaja.dto.Dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public abstract class KupacDto implements Dto {

    private Long id;

    @NotBlank(message = "Ime kupca je obavezno")
    @Size(max = 50, message = "Ime kupca moze imati najvise 50 karaktera")
    private String ime;

    @NotBlank(message = "Prezime kupca je obavezno")
    @Size(max = 50, message = "Prezime kupca moze imati najvise 50 karaktera")
    private String prezime;

    @Pattern(regexp = "^[0-9+()\\-\\s]{6,20}$", message = "Broj telefona nije validan")
    private String brojTelefona;

    private Long gradId;

    protected KupacDto() {
    }

    protected KupacDto(Long id, String ime, String prezime, String brojTelefona, Long gradId) {
        this.id = id;
        this.ime = ime;
        this.prezime = prezime;
        this.brojTelefona = brojTelefona;
        this.gradId = gradId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getBrojTelefona() {
        return brojTelefona;
    }

    public void setBrojTelefona(String brojTelefona) {
        this.brojTelefona = brojTelefona;
    }

    public Long getGradId() {
        return gradId;
    }

    public void setGradId(Long gradId) {
        this.gradId = gradId;
    }
}
