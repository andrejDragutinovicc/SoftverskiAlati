package com.prodaja.dto.impl;

import com.prodaja.dto.Dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;


/**
 * DTO objekat za klasu Prodavac.
 *
 * Sluzi za prenos podataka o prodavcu kroz REST sloj.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
public class ProdavacDto implements Dto {

    /**
     * Id prodavca kao Long
     */
    private Long id;

    /**
     * Ime prodavca kao String
     *
     * Ne sme biti prazno i ne sme biti duze od 50 karaktera
     */
    @NotBlank(message = "Ime prodavca je obavezno")
    @Size(max = 50, message = "Ime prodavca moze imati najvise 50 karaktera")
    private String ime;

    /**
     * Prezime prodavca kao String
     *
     * Ne sme biti prazno i ne sme biti duze od 50 karaktera
     */
    @NotBlank(message = "Prezime prodavca je obavezno")
    @Size(max = 50, message = "Prezime prodavca moze imati najvise 50 karaktera")
    private String prezime;

    /**
     * Korisnicko ime prodavca kao String
     *
     * Ne sme biti prazno i mora imati izmedju 4 i 50 karaktera
     */
    @NotBlank(message = "Korisnicko ime je obavezno")
    @Size(min = 4, max = 50, message = "Korisnicko ime mora imati izmedju 4 i 50 karaktera")
    private String korisnickoIme;

    /**
     * Sifra prodavca kao String
     *
     * Ne sme biti prazna i mora imati izmedju 6 i 100 karaktera
     */
    @NotBlank(message = "Sifra je obavezna")
    @Size(min = 6, max = 100, message = "Sifra mora imati izmedju 6 i 100 karaktera")
    private String sifra;

    /**
     * Plata prodavca kao Integer
     *
     * Ne sme biti negativna
     */
    @PositiveOrZero(message = "Plata ne sme biti negativna")
    private Integer plata;


    /**
     * Kreira objekat klase ProdavacDto i postavlja sve vrednosti na null
     */
    public ProdavacDto() {
    }

    /**
     * Kreira objekat klase ProdavacDto koji ima unete sve atribute
     *
     * @param id , id prodavca
     * @param ime , ime prodavca ne sme biti prazno i ne sme biti duze od 50 karaktera
     * @param prezime , prezime prodavca ne sme biti prazno i ne sme biti duze od 50 karaktera
     * @param korisnickoIme , korisnicko ime prodavca koje mora imati izmedju 4 i 50 karaktera
     * @param sifra , sifra prodavca koja mora imati izmedju 6 i 100 karaktera
     * @param plata , plata prodavca koja ne sme biti negativna
     */
    public ProdavacDto(Long id, String ime, String prezime, String korisnickoIme, String sifra, Integer plata) {
        this.id = id;
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.sifra = sifra;
        this.plata = plata;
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
}
