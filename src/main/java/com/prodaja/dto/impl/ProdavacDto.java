package com.prodaja.dto.impl;

import com.prodaja.dto.Dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public class ProdavacDto implements Dto {

    private Long id;

    @NotBlank(message = "Ime prodavca je obavezno")
    @Size(max = 50, message = "Ime prodavca moze imati najvise 50 karaktera")
    private String ime;

    @NotBlank(message = "Prezime prodavca je obavezno")
    @Size(max = 50, message = "Prezime prodavca moze imati najvise 50 karaktera")
    private String prezime;

    @NotBlank(message = "Korisnicko ime je obavezno")
    @Size(min = 4, max = 50, message = "Korisnicko ime mora imati izmedju 4 i 50 karaktera")
    private String korisnickoIme;

    @NotBlank(message = "Sifra je obavezna")
    @Size(min = 6, max = 100, message = "Sifra mora imati izmedju 6 i 100 karaktera")
    private String sifra;

    @PositiveOrZero(message = "Plata ne sme biti negativna")
    private Integer plata;

    public ProdavacDto() {
    }

    public ProdavacDto(Long id, String ime, String prezime, String korisnickoIme, String sifra, Integer plata) {
        this.id = id;
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.sifra = sifra;
        this.plata = plata;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getKorisnickoIme() {
        return korisnickoIme;
    }

    public void setKorisnickoIme(String korisnickoIme) {
        this.korisnickoIme = korisnickoIme;
    }

    public String getSifra() {
        return sifra;
    }

    public void setSifra(String sifra) {
        this.sifra = sifra;
    }

    public Integer getPlata() {
        return plata;
    }

    public void setPlata(Integer plata) {
        this.plata = plata;
    }
}
