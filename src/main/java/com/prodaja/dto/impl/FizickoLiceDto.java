package com.prodaja.dto.impl;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;


/**
 * DTO objekat za klasu FizickoLice.
 *
 * Nasledjuje KupacDto i dodatno sadrzi jmbg.
 * Sluzi za prenos podataka o fizickom licu kroz REST sloj.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
public class FizickoLiceDto extends KupacDto {

    /**
     * Jmbg fizickog lica kao String
     *
     * Ne sme biti prazan i mora sadrzati tacno 13 cifara
     */
    @NotBlank(message = "JMBG je obavezan")
    @Pattern(regexp = "\\d{13}", message = "JMBG mora sadrzati tacno 13 cifara")
    private String jmbg;


    /**
     * Kreira objekat klase FizickoLiceDto i postavlja sve vrednosti na null
     */
    public FizickoLiceDto() {
        super();
    }

    /**
     * Kreira objekat klase FizickoLiceDto koji ima unete sve atribute
     *
     * @param id , id fizickog lica
     * @param ime , ime fizickog lica ne sme biti prazno i ne sme biti duze od 50 karaktera
     * @param prezime , prezime fizickog lica ne sme biti prazno i ne sme biti duze od 50 karaktera
     * @param brojTelefona , broj telefona fizickog lica
     * @param gradId , id grada iz koga je fizicko lice
     * @param jmbg , jedinstveni maticni broj gradjana koji mora sadrzati tacno 13 cifara
     */
    public FizickoLiceDto(Long id, String ime, String prezime, String brojTelefona, Long gradId, String jmbg) {
        super(id, ime, prezime, brojTelefona, gradId);
        this.jmbg = jmbg;
    }

    /**
     * Vraca jmbg fizickog lica kao String
     *
     * @return Jmbg fizickog lica kao String
     */
    public String getJmbg() {
        return jmbg;
    }

    /**
     * Postavlja jmbg fizickog lica na unetu vrednost
     *
     * @param jmbg , novi jmbg fizickog lica kao String
     */
    public void setJmbg(String jmbg) {
        this.jmbg = jmbg;
    }
}
