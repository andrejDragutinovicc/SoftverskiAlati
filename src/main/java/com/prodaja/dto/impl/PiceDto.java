package com.prodaja.dto.impl;

import com.prodaja.dto.Dto;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;


/**
 * DTO objekat za klasu Pice.
 *
 * Sluzi za prenos podataka o picu kroz REST sloj.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
public class PiceDto implements Dto {

    /**
     * Id pica kao Long
     */
    private Long id;

    /**
     * Naziv pica kao String
     *
     * Ne sme biti prazan i ne sme biti duzi od 100 karaktera
     */
    @NotBlank(message = "Naziv pica je obavezan")
    @Size(max = 100, message = "Naziv pica moze imati najvise 100 karaktera")
    private String naziv;

    /**
     * Cena pica kao Double
     *
     * Ne sme biti null i ne sme biti negativna
     */
    @NotNull(message = "Cena pica je obavezna")
    @PositiveOrZero(message = "Cena pica ne sme biti negativna")
    private Double cenaPice;

    /**
     * Rok trajanja pica kao LocalDate
     *
     * Ne moze biti u proslosti
     */
    @FutureOrPresent(message = "Rok trajanja ne moze biti u proslosti")
    private LocalDate rokTrajanja;


    /**
     * Kreira objekat klase PiceDto i postavlja sve vrednosti na null
     */
    public PiceDto() {
    }

    /**
     * Kreira objekat klase PiceDto koji ima unete sve atribute
     *
     * @param id , id pica
     * @param naziv , naziv pica ne sme biti prazan i ne sme biti duzi od 100 karaktera
     * @param cenaPice , cena pica ne sme biti null i ne sme biti negativna
     * @param rokTrajanja , rok trajanja pica koji ne moze biti u proslosti
     */
    public PiceDto(Long id, String naziv, Double cenaPice, LocalDate rokTrajanja) {
        this.id = id;
        this.naziv = naziv;
        this.cenaPice = cenaPice;
        this.rokTrajanja = rokTrajanja;
    }

    /**
     * Vraca id pica
     *
     * @return Id pica kao Long
     */
    public Long getId() {
        return id;
    }

    /**
     * Postavlja id pica na unetu vrednost
     *
     * @param id pica kao Long
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Vraca naziv pica kao String
     *
     * @return Naziv pica kao String
     */
    public String getNaziv() {
        return naziv;
    }

    /**
     * Postavlja naziv pica na unetu vrednost
     *
     * @param naziv , novi naziv pica kao String
     */
    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    /**
     * Vraca cenu pica kao Double
     *
     * @return Cena pica kao Double
     */
    public Double getCenaPice() {
        return cenaPice;
    }

    /**
     * Postavlja cenu pica na unetu vrednost
     *
     * @param cenaPice , nova cena pica kao Double
     */
    public void setCenaPice(Double cenaPice) {
        this.cenaPice = cenaPice;
    }

    /**
     * Vraca rok trajanja pica kao LocalDate
     *
     * @return Rok trajanja pica kao LocalDate
     */
    public LocalDate getRokTrajanja() {
        return rokTrajanja;
    }

    /**
     * Postavlja rok trajanja pica na unetu vrednost
     *
     * @param rokTrajanja , novi rok trajanja pica kao LocalDate
     */
    public void setRokTrajanja(LocalDate rokTrajanja) {
        this.rokTrajanja = rokTrajanja;
    }
}
