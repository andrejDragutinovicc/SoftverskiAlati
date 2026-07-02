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
     * Ne sme da bude null, prazan i duzi od 100 karaktera
     */
    @Column(nullable = false, length = 100)
    private String naziv;

    /**
     * Cena pica kao Double
     *
     * Ne sme da bude null i ne sme biti negativna
     */
    @Column(nullable = false)
    private Double cenaPice;

    /**
     * Rok trajanja pica kao LocalDate
     *
     * Ako je unet, ne moze biti u proslosti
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
     * @param id id pica koji se pamti u bazi
     * @param naziv naziv pica, ne sme biti null, prazan niti duzi od 100 karaktera
     * @param cenaPice cena pica, ne sme biti null niti negativna
     * @param rokTrajanja rok trajanja pica, ako je unet ne moze biti u proslosti
     *
     * @throws java.lang.NullPointerException ako je uneti naziv ili cena null.
     * @throws java.lang.IllegalArgumentException ako je naziv prazan ili duzi od 100 karaktera,
     * ako je cena negativna, ili ako je rok trajanja u proslosti.
     */
    public Pice(Long id, String naziv, Double cenaPice, LocalDate rokTrajanja) {
        setId(id);
        setNaziv(naziv);
        setCenaPice(cenaPice);
        setRokTrajanja(rokTrajanja);
    }

    /**
     * Pravi objekat klase Pice, id postavlja na zadatu vrednost
     * a ostale vrednosti na null
     *
     * @param id id pica
     */
    public Pice(Long id) {
        setId(id);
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
     * @param id id pica kao Long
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
     * @param naziv novi naziv pica, ne sme biti null, prazan niti duzi od 100 karaktera
     *
     * @throws java.lang.NullPointerException ako je uneti naziv null.
     * @throws java.lang.IllegalArgumentException ako je uneti naziv prazan ili duzi od 100 karaktera.
     */
    public void setNaziv(String naziv) {
        if (naziv == null) {
            throw new NullPointerException("Naziv pica ne sme biti null");
        }
        if (naziv.isBlank()) {
            throw new IllegalArgumentException("Naziv pica ne sme biti prazan");
        }
        if (naziv.length() > 100) {
            throw new IllegalArgumentException("Naziv pica ne sme biti duzi od 100 karaktera");
        }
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
     * @param cenaPice nova cena pica, ne sme biti null niti negativna
     *
     * @throws java.lang.NullPointerException ako je uneta cena null.
     * @throws java.lang.IllegalArgumentException ako je uneta cena negativna.
     */
    public void setCenaPice(Double cenaPice) {
        if (cenaPice == null) {
            throw new NullPointerException("Cena pica ne sme biti null");
        }
        if (cenaPice < 0) {
            throw new IllegalArgumentException("Cena pica ne sme biti negativna");
        }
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
     * Rok trajanja nije obavezan pa sme biti null, ali ako je unet ne moze biti u proslosti.
     *
     * @param rokTrajanja novi rok trajanja pica kao LocalDate
     *
     * @throws java.lang.IllegalArgumentException ako je uneti rok trajanja u proslosti.
     */
    public void setRokTrajanja(LocalDate rokTrajanja) {
        if (rokTrajanja != null && rokTrajanja.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Rok trajanja ne moze biti u proslosti");
        }
        this.rokTrajanja = rokTrajanja;
    }
}
