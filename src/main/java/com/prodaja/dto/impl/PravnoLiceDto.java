package com.prodaja.dto.impl;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;


/**
 * DTO objekat za klasu PravnoLice.
 *
 * Nasledjuje KupacDto i dodatno sadrzi pib, maticni broj i naziv firme.
 * Sluzi za prenos podataka o pravnom licu kroz REST sloj.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
public class PravnoLiceDto extends KupacDto {

    /**
     * Pib pravnog lica kao String
     *
     * Ne sme biti prazan i mora sadrzati 8 ili 9 cifara
     */
    @NotBlank(message = "PIB je obavezan")
    @Pattern(regexp = "\\d{8,9}", message = "PIB mora sadrzati 8 ili 9 cifara")
    private String pib;

    /**
     * Maticni broj pravnog lica kao String
     *
     * Ne sme biti prazan i mora sadrzati tacno 8 cifara
     */
    @NotBlank(message = "Maticni broj je obavezan")
    @Pattern(regexp = "\\d{8}", message = "Maticni broj mora sadrzati tacno 8 cifara")
    private String maticniBroj;

    /**
     * Naziv firme pravnog lica kao String
     *
     * Ne sme biti prazan i ne sme biti duzi od 120 karaktera
     */
    @NotBlank(message = "Naziv firme je obavezan")
    @Size(max = 120, message = "Naziv firme moze imati najvise 120 karaktera")
    private String nazivFirme;


    /**
     * Kreira objekat klase PravnoLiceDto i postavlja sve vrednosti na null
     */
    public PravnoLiceDto() {
        super();
    }

    /**
     * Kreira objekat klase PravnoLiceDto koji ima unete sve atribute
     *
     * @param id , id pravnog lica
     * @param ime , ime kontakt osobe ne sme biti prazno i ne sme biti duze od 50 karaktera
     * @param prezime , prezime kontakt osobe ne sme biti prazno i ne sme biti duze od 50 karaktera
     * @param brojTelefona , broj telefona pravnog lica
     * @param gradId , id grada iz koga je pravno lice
     * @param pib , poreski identifikacioni broj koji mora sadrzati 8 ili 9 cifara
     * @param maticniBroj , maticni broj koji mora sadrzati tacno 8 cifara
     * @param nazivFirme , naziv firme ne sme biti prazan i ne sme biti duzi od 120 karaktera
     */
    public PravnoLiceDto(Long id, String ime, String prezime, String brojTelefona, Long gradId,
                         String pib, String maticniBroj, String nazivFirme) {
        super(id, ime, prezime, brojTelefona, gradId);
        this.pib = pib;
        this.maticniBroj = maticniBroj;
        this.nazivFirme = nazivFirme;
    }

    /**
     * Vraca pib pravnog lica kao String
     *
     * @return Pib pravnog lica kao String
     */
    public String getPib() {
        return pib;
    }

    /**
     * Postavlja pib pravnog lica na unetu vrednost
     *
     * @param pib , novi pib pravnog lica kao String
     */
    public void setPib(String pib) {
        this.pib = pib;
    }

    /**
     * Vraca maticni broj pravnog lica kao String
     *
     * @return Maticni broj pravnog lica kao String
     */
    public String getMaticniBroj() {
        return maticniBroj;
    }

    /**
     * Postavlja maticni broj pravnog lica na unetu vrednost
     *
     * @param maticniBroj , novi maticni broj pravnog lica kao String
     */
    public void setMaticniBroj(String maticniBroj) {
        this.maticniBroj = maticniBroj;
    }

    /**
     * Vraca naziv firme pravnog lica kao String
     *
     * @return Naziv firme pravnog lica kao String
     */
    public String getNazivFirme() {
        return nazivFirme;
    }

    /**
     * Postavlja naziv firme pravnog lica na unetu vrednost
     *
     * @param nazivFirme , novi naziv firme pravnog lica kao String
     */
    public void setNazivFirme(String nazivFirme) {
        this.nazivFirme = nazivFirme;
    }
}
