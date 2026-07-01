package com.prodaja.dto.impl;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class PravnoLiceDto extends KupacDto {

    @NotBlank(message = "PIB je obavezan")
    @Pattern(regexp = "\\d{8,9}", message = "PIB mora sadrzati 8 ili 9 cifara")
    private String pib;

    @NotBlank(message = "Maticni broj je obavezan")
    @Pattern(regexp = "\\d{8}", message = "Maticni broj mora sadrzati tacno 8 cifara")
    private String maticniBroj;

    @NotBlank(message = "Naziv firme je obavezan")
    @Size(max = 120, message = "Naziv firme moze imati najvise 120 karaktera")
    private String nazivFirme;

    public PravnoLiceDto() {
        super();
    }

    public PravnoLiceDto(Long id, String ime, String prezime, String brojTelefona, Long gradId,
                         String pib, String maticniBroj, String nazivFirme) {
        super(id, ime, prezime, brojTelefona, gradId);
        this.pib = pib;
        this.maticniBroj = maticniBroj;
        this.nazivFirme = nazivFirme;
    }

    public String getPib() {
        return pib;
    }

    public void setPib(String pib) {
        this.pib = pib;
    }

    public String getMaticniBroj() {
        return maticniBroj;
    }

    public void setMaticniBroj(String maticniBroj) {
        this.maticniBroj = maticniBroj;
    }

    public String getNazivFirme() {
        return nazivFirme;
    }

    public void setNazivFirme(String nazivFirme) {
        this.nazivFirme = nazivFirme;
    }
}
