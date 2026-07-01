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
     * @param id , id veze koji se pamti u bazi
     * @param datum , datum sticanja strucne spreme kao LocalDate
     * @param prodavac , prodavac koji poseduje strucnu spremu
     * @param strucnaSprema , strucna sprema koju prodavac poseduje
     */
    public Pss(Long id, LocalDate datum, Prodavac prodavac, StrucnaSprema strucnaSprema) {
        this.id = id;
        this.datum = datum;
        this.prodavac = prodavac;
        this.strucnaSprema = strucnaSprema;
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
     * @param prodavac , objekat klase Prodavac koji poseduje strucnu spremu
     */
    public void setProdavac(Prodavac prodavac) {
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
     * @param strucnaSprema , objekat klase StrucnaSprema koju prodavac poseduje
     */
    public void setStrucnaSprema(StrucnaSprema strucnaSprema) {
        this.strucnaSprema = strucnaSprema;
    }
}
