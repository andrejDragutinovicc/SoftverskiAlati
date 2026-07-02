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
     * Ne sme da bude null i mora sadrzati 8 ili 9 cifara
     */
    @Column(length = 20)
    private String pib;

    /**
     * Maticni broj pravnog lica kao String
     *
     * Ne sme da bude null i mora sadrzati tacno 8 cifara
     */
    @Column(length = 20)
    private String maticniBroj;

    /**
     * Naziv firme pravnog lica kao String
     *
     * Ne sme da bude null, prazan i duzi od 120 karaktera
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
     * @param id id pravnog lica koji se pamti u bazi
     * @param ime ime kontakt osobe, ne sme biti null, prazno niti duze od 50 karaktera
     * @param prezime prezime kontakt osobe, ne sme biti null, prazno niti duze od 50 karaktera
     * @param brojTelefona broj telefona pravnog lica, ako je unet mora imati izmedju 6 i 20 karaktera
     * @param grad grad iz koga je pravno lice
     * @param pib poreski identifikacioni broj, ne sme biti null i mora sadrzati 8 ili 9 cifara
     * @param maticniBroj maticni broj, ne sme biti null i mora sadrzati tacno 8 cifara
     * @param nazivFirme naziv firme, ne sme biti null, prazan niti duzi od 120 karaktera
     *
     * @throws java.lang.NullPointerException ako je uneto ime, prezime, pib, maticni broj
     * ili naziv firme null.
     * @throws java.lang.IllegalArgumentException ako neki od tekstualnih atributa ne zadovoljava
     * ogranicenja (prazan, prevelike duzine ili neispravan format).
     */
    public PravnoLice(Long id, String ime, String prezime, String brojTelefona, Grad grad,
                      String pib, String maticniBroj, String nazivFirme) {
        super(id, ime, prezime, brojTelefona, grad);
        setPib(pib);
        setMaticniBroj(maticniBroj);
        setNazivFirme(nazivFirme);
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
     * @param pib novi pib pravnog lica, ne sme biti null i mora sadrzati 8 ili 9 cifara
     *
     * @throws java.lang.NullPointerException ako je uneti pib null.
     * @throws java.lang.IllegalArgumentException ako uneti pib ne sadrzi 8 ili 9 cifara.
     */
    public void setPib(String pib) {
        if (pib == null) {
            throw new NullPointerException("PIB ne sme biti null");
        }
        if (!pib.matches("\\d{8,9}")) {
            throw new IllegalArgumentException("PIB mora sadrzati 8 ili 9 cifara");
        }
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
     * @param maticniBroj novi maticni broj pravnog lica, ne sme biti null i mora sadrzati tacno 8 cifara
     *
     * @throws java.lang.NullPointerException ako je uneti maticni broj null.
     * @throws java.lang.IllegalArgumentException ako uneti maticni broj ne sadrzi tacno 8 cifara.
     */
    public void setMaticniBroj(String maticniBroj) {
        if (maticniBroj == null) {
            throw new NullPointerException("Maticni broj ne sme biti null");
        }
        if (!maticniBroj.matches("\\d{8}")) {
            throw new IllegalArgumentException("Maticni broj mora sadrzati tacno 8 cifara");
        }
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
     * @param nazivFirme novi naziv firme, ne sme biti null, prazan niti duzi od 120 karaktera
     *
     * @throws java.lang.NullPointerException ako je uneti naziv firme null.
     * @throws java.lang.IllegalArgumentException ako je uneti naziv firme prazan ili duzi od 120 karaktera.
     */
    public void setNazivFirme(String nazivFirme) {
        if (nazivFirme == null) {
            throw new NullPointerException("Naziv firme ne sme biti null");
        }
        if (nazivFirme.isBlank()) {
            throw new IllegalArgumentException("Naziv firme ne sme biti prazan");
        }
        if (nazivFirme.length() > 120) {
            throw new IllegalArgumentException("Naziv firme ne sme biti duzi od 120 karaktera");
        }
        this.nazivFirme = nazivFirme;
    }
}
