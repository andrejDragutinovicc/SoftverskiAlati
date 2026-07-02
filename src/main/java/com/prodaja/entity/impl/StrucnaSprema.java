package com.prodaja.entity.impl;

import com.prodaja.entity.MyEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


/**
 * Predstavlja Strucnu spremu koju moze posedovati prodavac.
 *
 * Svaka strucna sprema ima naziv i sertifikat.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
@Entity
@Table(name = "strucna_sprema")
public class StrucnaSprema implements MyEntity {

    /**
     * Id strucne spreme kao Long
     *
     * Sam se generise ne unosi se
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Naziv strucne spreme kao String
     *
     * Ne sme da bude null, prazan i duzi od 100 karaktera
     */
    @Column(nullable = false, length = 100)
    private String naziv;

    /**
     * Sertifikat strucne spreme kao String
     */
    private String sertifikat;


    /**
     * Kreira objekat klase StrucnaSprema i postavlja sve vrednosti na null
     */
    public StrucnaSprema() {
    }

    /**
     * Kreira objekat klase StrucnaSprema koji ima unete sve atribute
     *
     * @param id id strucne spreme koji se pamti u bazi
     * @param naziv naziv strucne spreme, ne sme biti null, prazan niti duzi od 100 karaktera
     * @param sertifikat naziv sertifikata kao String
     *
     * @throws java.lang.NullPointerException ako je uneti naziv null.
     * @throws java.lang.IllegalArgumentException ako je uneti naziv prazan ili duzi od 100 karaktera.
     */
    public StrucnaSprema(Long id, String naziv, String sertifikat) {
        setId(id);
        setNaziv(naziv);
        setSertifikat(sertifikat);
    }

    /**
     * Pravi objekat klase StrucnaSprema, id postavlja na zadatu vrednost
     * a ostale vrednosti na null
     *
     * @param id id strucne spreme
     */
    public StrucnaSprema(Long id) {
        setId(id);
    }

    /**
     * Vraca id strucne spreme
     *
     * @return Id strucne spreme kao Long
     */
    public Long getId() {
        return id;
    }

    /**
     * Postavlja id strucne spreme na unetu vrednost
     *
     * @param id id strucne spreme kao Long
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Vraca naziv strucne spreme kao String
     *
     * @return Naziv strucne spreme kao String
     */
    public String getNaziv() {
        return naziv;
    }

    /**
     * Postavlja naziv strucne spreme na unetu vrednost
     *
     * @param naziv novi naziv strucne spreme, ne sme biti null, prazan niti duzi od 100 karaktera
     *
     * @throws java.lang.NullPointerException ako je uneti naziv null.
     * @throws java.lang.IllegalArgumentException ako je uneti naziv prazan ili duzi od 100 karaktera.
     */
    public void setNaziv(String naziv) {
        if (naziv == null) {
            throw new NullPointerException("Naziv strucne spreme ne sme biti null");
        }
        if (naziv.isBlank()) {
            throw new IllegalArgumentException("Naziv strucne spreme ne sme biti prazan");
        }
        if (naziv.length() > 100) {
            throw new IllegalArgumentException("Naziv strucne spreme ne sme biti duzi od 100 karaktera");
        }
        this.naziv = naziv;
    }

    /**
     * Vraca sertifikat strucne spreme kao String
     *
     * @return Sertifikat strucne spreme kao String
     */
    public String getSertifikat() {
        return sertifikat;
    }

    /**
     * Postavlja sertifikat strucne spreme na unetu vrednost
     *
     * @param sertifikat novi sertifikat strucne spreme kao String
     */
    public void setSertifikat(String sertifikat) {
        this.sertifikat = sertifikat;
    }
}
