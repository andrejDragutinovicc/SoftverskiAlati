package com.prodaja.dto.impl;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class FizickoLiceDto extends KupacDto {

    @NotBlank(message = "JMBG je obavezan")
    @Pattern(regexp = "\\d{13}", message = "JMBG mora sadrzati tacno 13 cifara")
    private String jmbg;

    public FizickoLiceDto() {
        super();
    }

    public FizickoLiceDto(Long id, String ime, String prezime, String brojTelefona, Long gradId, String jmbg) {
        super(id, ime, prezime, brojTelefona, gradId);
        this.jmbg = jmbg;
    }

    public String getJmbg() {
        return jmbg;
    }

    public void setJmbg(String jmbg) {
        this.jmbg = jmbg;
    }
}
