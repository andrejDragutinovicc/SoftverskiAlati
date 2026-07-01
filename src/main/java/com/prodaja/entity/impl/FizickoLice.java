package com.prodaja.entity.impl;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "fizicko_lice")
public class FizickoLice extends Kupac {

    @Column(length = 13)
    private String jmbg;

    public FizickoLice() {
        super();
    }

    public FizickoLice(Long id, String ime, String prezime, String brojTelefona, Grad grad, String jmbg) {
        super(id, ime, prezime, brojTelefona, grad);
        this.jmbg = jmbg;
    }

    public String getJmbg() {
        return jmbg;
    }

    public void setJmbg(String jmbg) {
        this.jmbg = jmbg;
    }
}
