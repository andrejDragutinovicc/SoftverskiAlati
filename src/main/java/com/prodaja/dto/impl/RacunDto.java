package com.prodaja.dto.impl;

import com.prodaja.dto.Dto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;
import java.time.LocalDate;


/**
 * DTO objekat za klasu Racun.
 *
 * Sluzi za prenos podataka o racunu kroz REST sloj.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
public class RacunDto implements Dto {

    /**
     * Id racuna kao Long
     */
    private Long id;

    /**
     * Datum izdavanja racuna kao LocalDate
     *
     * Ne sme biti null i ne moze biti u buducnosti
     */
    @NotNull(message = "Datum racuna je obavezan")
    @PastOrPresent(message = "Datum racuna ne moze biti u buducnosti")
    private LocalDate datum;

    /**
     * Ukupan iznos racuna kao Double
     *
     * Ne sme biti negativan
     */
    @PositiveOrZero(message = "Ukupan iznos ne sme biti negativan")
    private Double ukupanIznos;

    /**
     * Id prodavca koji je izdao racun kao Long
     *
     * Ne sme biti null
     */
    @NotNull(message = "Prodavac je obavezan")
    private Long prodavacId;

    /**
     * Id kupca kome je racun dodeljen kao Long
     *
     * Ne sme biti null
     */
    @NotNull(message = "Kupac je obavezan")
    private Long kupacId;


    /**
     * Kreira objekat klase RacunDto i postavlja sve vrednosti na null
     */
    public RacunDto() {
    }

    /**
     * Kreira objekat klase RacunDto koji ima unete sve atribute
     *
     * @param id , id racuna
     * @param datum , datum izdavanja racuna koji ne moze biti u buducnosti
     * @param ukupanIznos , ukupan iznos racuna koji ne sme biti negativan
     * @param prodavacId , id prodavca ne sme biti null
     * @param kupacId , id kupca ne sme biti null
     */
    public RacunDto(Long id, LocalDate datum, Double ukupanIznos, Long prodavacId, Long kupacId) {
        this.id = id;
        this.datum = datum;
        this.ukupanIznos = ukupanIznos;
        this.prodavacId = prodavacId;
        this.kupacId = kupacId;
    }

    /**
     * Vraca id racuna
     *
     * @return Id racuna kao Long
     */
    public Long getId() {
        return id;
    }

    /**
     * Postavlja id racuna na unetu vrednost
     *
     * @param id racuna kao Long
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Vraca datum izdavanja racuna kao LocalDate
     *
     * @return Datum izdavanja racuna kao LocalDate
     */
    public LocalDate getDatum() {
        return datum;
    }

    /**
     * Postavlja datum izdavanja racuna na unetu vrednost
     *
     * @param datum , novi datum izdavanja racuna kao LocalDate
     */
    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    /**
     * Vraca ukupan iznos racuna kao Double
     *
     * @return Ukupan iznos racuna kao Double
     */
    public Double getUkupanIznos() {
        return ukupanIznos;
    }

    /**
     * Postavlja ukupan iznos racuna na unetu vrednost
     *
     * @param ukupanIznos , novi ukupan iznos racuna kao Double
     */
    public void setUkupanIznos(Double ukupanIznos) {
        this.ukupanIznos = ukupanIznos;
    }

    /**
     * Vraca id prodavca koji je izdao racun
     *
     * @return Id prodavca kao Long
     */
    public Long getProdavacId() {
        return prodavacId;
    }

    /**
     * Postavlja id prodavca koji je izdao racun na unetu vrednost
     *
     * @param prodavacId , novi id prodavca kao Long
     */
    public void setProdavacId(Long prodavacId) {
        this.prodavacId = prodavacId;
    }

    /**
     * Vraca id kupca kome je racun dodeljen
     *
     * @return Id kupca kao Long
     */
    public Long getKupacId() {
        return kupacId;
    }

    /**
     * Postavlja id kupca kome je racun dodeljen na unetu vrednost
     *
     * @param kupacId , novi id kupca kao Long
     */
    public void setKupacId(Long kupacId) {
        this.kupacId = kupacId;
    }
}
