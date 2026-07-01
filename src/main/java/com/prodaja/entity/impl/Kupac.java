package com.prodaja.entity.impl;

import com.prodaja.entity.MyEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.List;


/**
 * Predstavlja Kupca koji kupuje pice.
 *
 * Kupac je apstraktna klasa iz koje se nasledjuju FizickoLice i PravnoLice.
 * Svaki kupac ima ime, prezime, broj telefona i grad iz koga dolazi.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
@Entity
@Table(name = "kupac")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Kupac implements MyEntity {


	/**
	 * Id kupca kao Long
	 *
	 * Sam se generise ne unosi se
	 */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Ime kupca kao String
     *
     * Ne sme da bude null i duzi od 50 karaktera
     */
    @Column(nullable = false, length = 50)
    private String ime;

    /**
     * Prezime kupca kao String
     *
     * Ne sme da bude null i duzi od 50 karaktera
     */
    @Column(nullable = false, length = 50)
    private String prezime;

    /**
     * Broj telefona kupca kao String
     */
    private String brojTelefona;

    /**
     * Veza vise prema jedan,
     * Vise kupaca moze biti iz istog grada
     */
    @ManyToOne
    @JoinColumn(name = "grad_id")
    private Grad grad;

    /**
     * Veza jedan prema vise,
     * Svaki kupac moze imati jedan ili vise racuna
     */
    @OneToMany(mappedBy = "kupac")
    private List<Racun> racuni;


    /**
     * Kreira objekat klase Kupac i postavlja sve vrednosti na null
     */
    protected Kupac() {
    }

    /**
     * Kreira objekat klase Kupac koji ima unete zajednicke atribute
     *
     * @param id , id kupca koji se pamti u bazi
     * @param ime , ime kupca ne sme biti null i ne sme biti duze od 50 karaktera
     * @param prezime , prezime kupca ne sme biti null i ne sme biti duze od 50 karaktera
     * @param brojTelefona , broj telefona kupca
     * @param grad , grad iz koga je kupac
     */
    protected Kupac(Long id, String ime, String prezime, String brojTelefona, Grad grad) {
        this.id = id;
        this.ime = ime;
        this.prezime = prezime;
        this.brojTelefona = brojTelefona;
        this.grad = grad;
    }

    /**
     * Vraca id kupca
     *
     * @return Id kupca kao Long
     */
    public Long getId() {
        return id;
    }

    /**
     * Postavlja id kupca na unetu vrednost
     *
     * @param id kupca kao Long
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Vraca ime kupca kao String
     *
     * @return Ime kupca kao String
     */
    public String getIme() {
        return ime;
    }

    /**
     * Postavlja ime kupca na unetu vrednost
     *
     * @param ime , novo ime kupca kao String
     */
    public void setIme(String ime) {
        this.ime = ime;
    }

    /**
     * Vraca prezime kupca kao String
     *
     * @return Prezime kupca kao String
     */
    public String getPrezime() {
        return prezime;
    }

    /**
     * Postavlja prezime kupca na unetu vrednost
     *
     * @param prezime , novo prezime kupca kao String
     */
    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    /**
     * Vraca broj telefona kupca kao String
     *
     * @return Broj telefona kupca kao String
     */
    public String getBrojTelefona() {
        return brojTelefona;
    }

    /**
     * Postavlja broj telefona kupca na unetu vrednost
     *
     * @param brojTelefona , novi broj telefona kupca kao String
     */
    public void setBrojTelefona(String brojTelefona) {
        this.brojTelefona = brojTelefona;
    }

    /**
     * Vraca grad iz koga je kupac
     *
     * @return Grad kao objekat klase Grad
     */
    public Grad getGrad() {
        return grad;
    }

    /**
     * Postavlja grad iz koga je kupac na unetu vrednost
     *
     * @param grad , objekat klase Grad iz koga je kupac
     */
    public void setGrad(Grad grad) {
        this.grad = grad;
    }

    /**
     * Vraca listu racuna koji pripadaju kupcu
     *
     * @return Lista objekata klase Racun koji pripadaju kupcu
     */
    public List<Racun> getRacuni() {
        return racuni;
    }

    /**
     * Postavlja listu racuna koji pripadaju kupcu
     *
     * @param racuni , Lista objekata klase Racun koji pripadaju kupcu
     */
    public void setRacuni(List<Racun> racuni) {
        this.racuni = racuni;
    }
}
