package com.prodaja.entity.impl;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "pravno_lice")
public class PravnoLice extends Kupac {

    @Column(length = 20)
    private String pib;

    @Column(length = 20)
    private String maticniBroj;

    @Column(length = 120)
    private String nazivFirme;

    public PravnoLice() {
        super();
    }

    public PravnoLice(Long id, String ime, String prezime, String brojTelefona, Grad grad,
                      String pib, String maticniBroj, String nazivFirme) {
        super(id, ime, prezime, brojTelefona, grad);
        this.pib = pib;
        this.maticniBroj = maticniBroj;
        this.nazivFirme = nazivFirme;
    }

    public String getPib() {
        return pib;
    }

    public void setPib(String pib) {
        this.pib = pib;
    }

    public String getMaticniBroj() {
        return maticniBroj;
    }

    public void setMaticniBroj(String maticniBroj) {
        this.maticniBroj = maticniBroj;
    }

    public String getNazivFirme() {
        return nazivFirme;
    }

    public void setNazivFirme(String nazivFirme) {
        this.nazivFirme = nazivFirme;
    }
}
