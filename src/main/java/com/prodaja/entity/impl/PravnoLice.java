package com.prodaja.entity.impl;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;


/**
 * Predstavlja Pravno lice kao vrstu Kupca.
 *
 * Pravno lice nasledjuje klasu Kupac i dodatno ima pib, maticni broj i naziv firme.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
@Entity
@Table(name = "pravno_lice")
public class PravnoLice extends Kupac {

    /**
     * Pib pravnog lica kao String
     *
     * Ne sme biti duzi od 20 karaktera
     */
    @Column(length = 20)
    private String pib;

    /**
     * Maticni broj pravnog lica kao String
     *
     * Ne sme biti duzi od 20 karaktera
     */
    @Column(length = 20)
    private String maticniBroj;

    /**
     * Naziv firme pravnog lica kao String
     *
     * Ne sme biti duzi od 120 karaktera
     */
    @Column(length = 120)
    private String nazivFirme;


    /**
     * Kreira objekat klase PravnoLice i postavlja sve vrednosti na null
     */
    public PravnoLice() {
        super();
    }

    /**
     * Kreira objekat klase PravnoLice koji ima unete sve atribute
     *
     * @param id , id pravnog lica koji se pamti u bazi
     * @param ime , ime kontakt osobe ne sme biti null i ne sme biti duze od 50 karaktera
     * @param prezime , prezime kontakt osobe ne sme biti null i ne sme biti duze od 50 karaktera
     * @param brojTelefona , broj telefona pravnog lica
     * @param grad , grad iz koga je pravno lice
     * @param pib , poreski identifikacioni broj ne sme biti duzi od 20 karaktera
     * @param maticniBroj , maticni broj ne sme biti duzi od 20 karaktera
     * @param nazivFirme , naziv firme ne sme biti duzi od 120 karaktera
     */
    public PravnoLice(Long id, String ime, String prezime, String brojTelefona, Grad grad,
                      String pib, String maticniBroj, String nazivFirme) {
        super(id, ime, prezime, brojTelefona, grad);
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
