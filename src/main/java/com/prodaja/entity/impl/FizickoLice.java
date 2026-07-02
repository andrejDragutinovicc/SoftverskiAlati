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
     * Ne sme da bude null i mora sadrzati tacno 13 cifara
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
     * @param id id fizickog lica koji se pamti u bazi
     * @param ime ime fizickog lica, ne sme biti null, prazno niti duze od 50 karaktera
     * @param prezime prezime fizickog lica, ne sme biti null, prazno niti duze od 50 karaktera
     * @param brojTelefona broj telefona fizickog lica, ako je unet mora imati izmedju 6 i 20 karaktera
     * @param grad grad iz koga je fizicko lice
     * @param jmbg jedinstveni maticni broj gradjana, ne sme biti null i mora sadrzati tacno 13 cifara
     *
     * @throws java.lang.NullPointerException ako je uneto ime, prezime ili jmbg null.
     * @throws java.lang.IllegalArgumentException ako je ime ili prezime prazno ili duze od
     * 50 karaktera, ako broj telefona nije u ispravnom formatu, ili ako jmbg ne sadrzi tacno 13 cifara.
     */
    public FizickoLice(Long id, String ime, String prezime, String brojTelefona, Grad grad, String jmbg) {
        super(id, ime, prezime, brojTelefona, grad);
        setJmbg(jmbg);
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
     * @param jmbg novi jmbg fizickog lica, ne sme biti null i mora sadrzati tacno 13 cifara
     *
     * @throws java.lang.NullPointerException ako je uneti jmbg null.
     * @throws java.lang.IllegalArgumentException ako uneti jmbg ne sadrzi tacno 13 cifara.
     */
    public void setJmbg(String jmbg) {
        if (jmbg == null) {
            throw new NullPointerException("JMBG ne sme biti null");
        }
        if (!jmbg.matches("\\d{13}")) {
            throw new IllegalArgumentException("JMBG mora sadrzati tacno 13 cifara");
        }
        this.jmbg = jmbg;
    }
}
