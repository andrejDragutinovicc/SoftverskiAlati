package com.prodaja.dto.impl;

import com.prodaja.dto.Dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


/**
 * DTO objekat za klasu StrucnaSprema.
 *
 * Sluzi za prenos podataka o strucnoj spremi kroz REST sloj.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
public class StrucnaSpremaDto implements Dto {

    /**
     * Id strucne spreme kao Long
     */
    private Long id;

    /**
     * Naziv strucne spreme kao String
     *
     * Ne sme biti prazan i ne sme biti duzi od 100 karaktera
     */
    @NotBlank(message = "Naziv strucne spreme je obavezan")
    @Size(max = 100, message = "Naziv strucne spreme moze imati najvise 100 karaktera")
    private String naziv;

    /**
     * Sertifikat strucne spreme kao String
     */
    private String sertifikat;


    /**
     * Kreira objekat klase StrucnaSpremaDto i postavlja sve vrednosti na null
     */
    public StrucnaSpremaDto() {
    }

    /**
     * Kreira objekat klase StrucnaSpremaDto koji ima unete sve atribute
     *
     * @param id , id strucne spreme
     * @param naziv , naziv strucne spreme ne sme biti prazan i ne sme biti duzi od 100 karaktera
     * @param sertifikat , naziv sertifikata kao String
     */
    public StrucnaSpremaDto(Long id, String naziv, String sertifikat) {
        this.id = id;
        this.naziv = naziv;
        this.sertifikat = sertifikat;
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
     * @param id strucne spreme kao Long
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
     * @param naziv , novi naziv strucne spreme kao String
     */
    public void setNaziv(String naziv) {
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
     * @param sertifikat , novi sertifikat strucne spreme kao String
     */
    public void setSertifikat(String sertifikat) {
        this.sertifikat = sertifikat;
    }
}
