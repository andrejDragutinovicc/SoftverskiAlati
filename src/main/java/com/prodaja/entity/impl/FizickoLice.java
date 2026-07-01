package com.prodaja.entity.impl;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;


/**
 * Predstavlja Fizicko lice kao vrstu Kupca.
 *
 * Fizicko lice nasledjuje klasu Kupac i dodatno ima jmbg.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
@Entity
@Table(name = "fizicko_lice")
public class FizickoLice extends Kupac {

    /**
     * Jmbg fizickog lica kao String
     *
     * Ne sme biti duzi od 13 karaktera
     */
    @Column(length = 13)
    private String jmbg;


    /**
     * Kreira objekat klase FizickoLice i postavlja sve vrednosti na null
     */
    public FizickoLice() {
        super();
    }

    /**
     * Kreira objekat klase FizickoLice koji ima unete sve atribute
     *
     * @param id , id fizickog lica koji se pamti u bazi
     * @param ime , ime fizickog lica ne sme biti null i ne sme biti duze od 50 karaktera
     * @param prezime , prezime fizickog lica ne sme biti null i ne sme biti duze od 50 karaktera
     * @param brojTelefona , broj telefona fizickog lica
     * @param grad , grad iz koga je fizicko lice
     * @param jmbg , jedinstveni maticni broj gradjana ne sme biti duzi od 13 karaktera
     */
    public FizickoLice(Long id, String ime, String prezime, String brojTelefona, Grad grad, String jmbg) {
        super(id, ime, prezime, brojTelefona, grad);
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
