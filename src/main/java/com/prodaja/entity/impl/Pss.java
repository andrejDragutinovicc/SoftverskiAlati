package com.prodaja.entity.impl;

import com.prodaja.entity.MyEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;


/**
 * Predstavlja vezu izmedju Prodavca i Strucne spreme (Pss).
 *
 * Povezuje prodavca sa strucnom spremom koju poseduje i pamti datum sticanja.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
@Entity
@Table(name = "pss")
public class Pss implements MyEntity {

    /**
     * Id veze kao Long
     *
     * Sam se generise ne unosi se
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Datum sticanja strucne spreme kao LocalDate
     *
     * Ne sme da bude null i ne moze biti u buducnosti
     */
    private LocalDate datum;

    /**
     * Veza vise prema jedan,
     * Jedan prodavac moze imati vise strucnih sprema
     */
    @ManyToOne
    @JoinColumn(name = "prodavac_id")
    private Prodavac prodavac;

    /**
     * Veza vise prema jedan,
     * Jednu strucnu spremu moze imati vise prodavaca
     */
    @ManyToOne
    @JoinColumn(name = "strucna_sprema_id")
    private StrucnaSprema strucnaSprema;


    /**
     * Kreira objekat klase Pss i postavlja sve vrednosti na null
     */
    public Pss() {
    }

    /**
     * Kreira objekat klase Pss koji ima unete sve atribute
     *
     * @param id id veze koji se pamti u bazi
     * @param datum datum sticanja strucne spreme, ne sme biti null niti u buducnosti
     * @param prodavac prodavac koji poseduje strucnu spremu, ne sme biti null
     * @param strucnaSprema strucna sprema koju prodavac poseduje, ne sme biti null
     *
     * @throws java.lang.NullPointerException ako je uneti datum, prodavac ili strucna sprema null.
     * @throws java.lang.IllegalArgumentException ako je uneti datum u buducnosti.
     */
    public Pss(Long id, LocalDate datum, Prodavac prodavac, StrucnaSprema strucnaSprema) {
        setId(id);
        setDatum(datum);
        setProdavac(prodavac);
        setStrucnaSprema(strucnaSprema);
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
     * @param id id veze kao Long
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
     * @param datum novi datum sticanja, ne sme biti null niti u buducnosti
     *
     * @throws java.lang.NullPointerException ako je uneti datum null.
     * @throws java.lang.IllegalArgumentException ako je uneti datum u buducnosti.
     */
    public void setDatum(LocalDate datum) {
        if (datum == null) {
            throw new NullPointerException("Datum sticanja ne sme biti null");
        }
        if (datum.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Datum sticanja ne moze biti u buducnosti");
        }
        this.datum = datum;
    }

    /**
     * Vraca prodavca koji poseduje strucnu spremu
     *
     * @return Prodavac kao objekat klase Prodavac
     */
    public Prodavac getProdavac() {
        return prodavac;
    }

    /**
     * Postavlja prodavca koji poseduje strucnu spremu
     *
     * @param prodavac objekat klase Prodavac koji poseduje strucnu spremu, ne sme biti null
     *
     * @throws java.lang.NullPointerException ako je uneti prodavac null.
     */
    public void setProdavac(Prodavac prodavac) {
        if (prodavac == null) {
            throw new NullPointerException("Prodavac ne sme biti null");
        }
        this.prodavac = prodavac;
    }

    /**
     * Vraca strucnu spremu koju prodavac poseduje
     *
     * @return Strucna sprema kao objekat klase StrucnaSprema
     */
    public StrucnaSprema getStrucnaSprema() {
        return strucnaSprema;
    }

    /**
     * Postavlja strucnu spremu koju prodavac poseduje
     *
     * @param strucnaSprema objekat klase StrucnaSprema koju prodavac poseduje, ne sme biti null
     *
     * @throws java.lang.NullPointerException ako je uneta strucna sprema null.
     */
    public void setStrucnaSprema(StrucnaSprema strucnaSprema) {
        if (strucnaSprema == null) {
            throw new NullPointerException("Strucna sprema ne sme biti null");
        }
        this.strucnaSprema = strucnaSprema;
    }
}
