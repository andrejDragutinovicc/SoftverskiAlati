package com.prodaja.dto.impl;

import com.prodaja.dto.Dto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import java.time.LocalDate;


/**
 * DTO objekat za klasu Pss.
 *
 * Sluzi za prenos podataka o vezi izmedju prodavca i strucne spreme
 * kroz REST sloj.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
public class PssDto implements Dto {

    /**
     * Id veze kao Long
     */
    private Long id;

    /**
     * Datum sticanja strucne spreme kao LocalDate
     *
     * Ne sme biti null i ne moze biti u buducnosti
     */
    @NotNull(message = "Datum sticanja je obavezan")
    @PastOrPresent(message = "Datum sticanja ne moze biti u buducnosti")
    private LocalDate datum;

    /**
     * Id prodavca kao Long
     *
     * Ne sme biti null
     */
    @NotNull(message = "Prodavac je obavezan")
    private Long prodavacId;

    /**
     * Id strucne spreme kao Long
     *
     * Ne sme biti null
     */
    @NotNull(message = "Strucna sprema je obavezna")
    private Long strucnaSpremaId;


    /**
     * Kreira objekat klase PssDto i postavlja sve vrednosti na null
     */
    public PssDto() {
    }

    /**
     * Kreira objekat klase PssDto koji ima unete sve atribute
     *
     * @param id , id veze
     * @param datum , datum sticanja strucne spreme koji ne moze biti u buducnosti
     * @param prodavacId , id prodavca ne sme biti null
     * @param strucnaSpremaId , id strucne spreme ne sme biti null
     */
    public PssDto(Long id, LocalDate datum, Long prodavacId, Long strucnaSpremaId) {
        this.id = id;
        this.datum = datum;
        this.prodavacId = prodavacId;
        this.strucnaSpremaId = strucnaSpremaId;
    }

    /**
     * Vraca id veze
     *
     * @return Id veze kao Long
     */
    public Long getId() {
        return id;
    }

    /**
     * Postavlja id veze na unetu vrednost
     *
     * @param id veze kao Long
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Vraca datum sticanja strucne spreme kao LocalDate
     *
     * @return Datum sticanja strucne spreme kao LocalDate
     */
    public LocalDate getDatum() {
        return datum;
    }

    /**
     * Postavlja datum sticanja strucne spreme na unetu vrednost
     *
     * @param datum , novi datum sticanja strucne spreme kao LocalDate
     */
    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    /**
     * Vraca id prodavca
     *
     * @return Id prodavca kao Long
     */
    public Long getProdavacId() {
        return prodavacId;
    }

    /**
     * Postavlja id prodavca na unetu vrednost
     *
     * @param prodavacId , novi id prodavca kao Long
     */
    public void setProdavacId(Long prodavacId) {
        this.prodavacId = prodavacId;
    }

    /**
     * Vraca id strucne spreme
     *
     * @return Id strucne spreme kao Long
     */
    public Long getStrucnaSpremaId() {
        return strucnaSpremaId;
    }

    /**
     * Postavlja id strucne spreme na unetu vrednost
     *
     * @param strucnaSpremaId , novi id strucne spreme kao Long
     */
    public void setStrucnaSpremaId(Long strucnaSpremaId) {
        this.strucnaSpremaId = strucnaSpremaId;
    }
}
