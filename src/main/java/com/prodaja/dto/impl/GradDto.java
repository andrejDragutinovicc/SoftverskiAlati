package com.prodaja.dto.impl;

import com.prodaja.dto.Dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


/**
 * DTO objekat za klasu Grad.
 *
 * Sluzi za prenos podataka o gradu kroz REST sloj.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
public class GradDto implements Dto {

    /**
     * Id grada kao Long
     */
    private Long id;

    /**
     * Naziv grada kao String
     *
     * Ne sme biti prazan i ne sme biti duzi od 100 karaktera
     */
    @NotBlank(message = "Naziv grada je obavezan")
    @Size(max = 100, message = "Naziv grada moze imati najvise 100 karaktera")
    private String naziv;


    /**
     * Kreira objekat klase GradDto i postavlja sve vrednosti na null
     */
    public GradDto() {
    }

    /**
     * Kreira objekat klase GradDto koji ima unet id i naziv
     *
     * @param id , id grada
     * @param naziv , naziv grada ne sme biti prazan i ne sme biti duzi od 100 karaktera
     */
    public GradDto(Long id, String naziv) {
        this.id = id;
        this.naziv = naziv;
    }

    /**
     * Vraca id grada
     *
     * @return Id grada kao Long
     */
    public Long getId() {
        return id;
    }

    /**
     * Postavlja id grada na unetu vrednost
     *
     * @param id grada kao Long
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Vraca naziv grada kao String
     *
     * @return Naziv grada kao String
     */
    public String getNaziv() {
        return naziv;
    }

    /**
     * Postavlja naziv grada na unetu vrednost
     *
     * @param naziv , novi naziv grada kao String
     */
    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }
}
