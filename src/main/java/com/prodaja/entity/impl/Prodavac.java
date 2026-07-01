package com.prodaja.entity.impl;

import com.prodaja.entity.MyEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.List;


/**
 * Predstavlja Prodavca koji izdaje racune.
 *
 * Svaki prodavac ima ime, prezime, korisnicko ime, sifru i platu.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
@Entity
@Table(name = "prodavac")
public class Prodavac implements MyEntity {

    /**
     * Id prodavca kao Long
     *
     * Sam se generise ne unosi se
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Ime prodavca kao String
     *
     * Ne sme da bude null i duzi od 50 karaktera
     */
    @Column(nullable = false, length = 50)
    private String ime;

    /**
     * Prezime prodavca kao String
     *
     * Ne sme da bude null i duzi od 50 karaktera
     */
    @Column(nullable = false, length = 50)
    private String prezime;

    /**
     * Korisnicko ime prodavca kao String
     *
     * Ne sme da bude null i duzi od 50 karaktera
     */
    @Column(nullable = false, length = 50)
    private String korisnickoIme;

    /**
     * Sifra prodavca kao String
     *
     * Ne sme da bude null i duza od 100 karaktera
     */
    @Column(nullable = false, length = 100)
    private String sifra;

    /**
     * Plata prodavca kao Integer
     */
    private Integer plata;

    /**
     * Veza jedan prema vise,
     * Svaki prodavac moze izdati jedan ili vise racuna
     */
    @OneToMany(mappedBy = "prodavac")
    private List<Racun> racuni;


    /**
     * Kreira objekat klase Prodavac i postavlja sve vrednosti na null
     */
    public Prodavac() {
    }

    /**
     * Kreira objekat klase Prodavac koji ima unete sve atribute
     *
     * @param id , id prodavca koji se pamti u bazi
     * @param ime , ime prodavca ne sme biti null i ne sme biti duze od 50 karaktera
     * @param prezime , prezime prodavca ne sme biti null i ne sme biti duze od 50 karaktera
     * @param korisnickoIme , korisnicko ime prodavca ne sme biti null i ne sme biti duze od 50 karaktera
     * @param sifra , sifra prodavca ne sme biti null i ne sme biti duza od 100 karaktera
     * @param plata , plata prodavca kao ceo broj
     */
    public Prodavac(Long id, String ime, String prezime, String korisnickoIme, String sifra, Integer plata) {
        this.id = id;
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.sifra = sifra;
        this.plata = plata;
    }

    /**
     * Pravi objekat klase Prodavac, id postavlja na zadatu vrednost
     * a ostale vrednosti na null
     *
     * @param id , id prodavca
     */
    public Prodavac(Long id) {
        this.id = id;
    }

    /**
     * Vraca id prodavca
     *
     * @return Id prodavca kao Long
     */
    public Long getId() {
        return id;
    }

    /**
     * Postavlja id prodavca na unetu vrednost
     *
     * @param id prodavca kao Long
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Vraca ime prodavca kao String
     *
     * @return Ime prodavca kao String
     */
    public String getIme() {
        return ime;
    }

    /**
     * Postavlja ime prodavca na unetu vrednost
     *
     * @param ime , novo ime prodavca kao String
     */
    public void setIme(String ime) {
        this.ime = ime;
    }

    /**
     * Vraca prezime prodavca kao String
     *
     * @return Prezime prodavca kao String
     */
    public String getPrezime() {
        return prezime;
    }

    /**
     * Postavlja prezime prodavca na unetu vrednost
     *
     * @param prezime , novo prezime prodavca kao String
     */
    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    /**
     * Vraca korisnicko ime prodavca kao String
     *
     * @return Korisnicko ime prodavca kao String
     */
    public String getKorisnickoIme() {
        return korisnickoIme;
    }

    /**
     * Postavlja korisnicko ime prodavca na unetu vrednost
     *
     * @param korisnickoIme , novo korisnicko ime prodavca kao String
     */
    public void setKorisnickoIme(String korisnickoIme) {
        this.korisnickoIme = korisnickoIme;
    }

    /**
     * Vraca sifru prodavca kao String
     *
     * @return Sifra prodavca kao String
     */
    public String getSifra() {
        return sifra;
    }

    /**
     * Postavlja sifru prodavca na unetu vrednost
     *
     * @param sifra , nova sifra prodavca kao String
     */
    public void setSifra(String sifra) {
        this.sifra = sifra;
    }

    /**
     * Vraca platu prodavca kao Integer
     *
     * @return Plata prodavca kao Integer
     */
    public Integer getPlata() {
        return plata;
    }

    /**
     * Postavlja platu prodavca na unetu vrednost
     *
     * @param plata , nova plata prodavca kao Integer
     */
    public void setPlata(Integer plata) {
        this.plata = plata;
    }

    /**
     * Vraca listu racuna koje je prodavac izdao
     *
     * @return Lista objekata klase Racun koje je prodavac izdao
     */
    public List<Racun> getRacuni() {
        return racuni;
    }

    /**
     * Postavlja listu racuna koje je prodavac izdao
     *
     * @param racuni , Lista objekata klase Racun koje je prodavac izdao
     */
    public void setRacuni(List<Racun> racuni) {
        this.racuni = racuni;
    }
}
