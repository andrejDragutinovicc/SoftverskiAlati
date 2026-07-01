package com.prodaja.entity.impl;

import com.prodaja.entity.MyEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;


/**
 * Predstavlja Pice koje se prodaje.
 *
 * Svako pice ima naziv, cenu i rok trajanja.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
@Entity
@Table(name = "pice")
public class Pice implements MyEntity {

    /**
     * Id pica kao Long
     *
     * Sam se generise ne unosi se
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Naziv pica kao String
     *
     * Ne sme da bude null i duzi od 100 karaktera
     */
    @Column(nullable = false, length = 100)
    private String naziv;

    /**
     * Cena pica kao Double
     *
     * Ne sme da bude null
     */
    @Column(nullable = false)
    private Double cenaPice;

    /**
     * Rok trajanja pica kao LocalDate
     */
    private LocalDate rokTrajanja;


    /**
     * Kreira objekat klase Pice i postavlja sve vrednosti na null
     */
    public Pice() {
    }

    /**
     * Kreira objekat klase Pice koji ima unete sve atribute
     *
     * @param id , id pica koji se pamti u bazi
     * @param naziv , naziv pica ne sme biti null i ne sme biti duzi od 100 karaktera
     * @param cenaPice , cena pica ne sme biti null
     * @param rokTrajanja , rok trajanja pica kao datum
     */
    public Pice(Long id, String naziv, Double cenaPice, LocalDate rokTrajanja) {
        this.id = id;
        this.naziv = naziv;
        this.cenaPice = cenaPice;
        this.rokTrajanja = rokTrajanja;
    }

    /**
     * Pravi objekat klase Pice, id postavlja na zadatu vrednost
     * a ostale vrednosti na null
     *
     * @param id , id pica
     */
    public Pice(Long id) {
        this.id = id;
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
