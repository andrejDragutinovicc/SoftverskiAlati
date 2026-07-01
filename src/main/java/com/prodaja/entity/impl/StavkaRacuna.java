package com.prodaja.entity.impl;

import com.prodaja.entity.MyEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "stavka_racuna")
public class StavkaRacuna implements MyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer rb;

    private Integer kolicina;

    private Double prodajnaCena;

    private Double prodajnaVrednost;

    @ManyToOne
    @JoinColumn(name = "racun_id")
    private Racun racun;

    @ManyToOne
    @JoinColumn(name = "pice_id")
    private Pice pice;

    public StavkaRacuna() {
    }

    public StavkaRacuna(Long id, Integer rb, Integer kolicina, Double prodajnaCena,
                        Double prodajnaVrednost, Racun racun, Pice pice) {
        this.id = id;
        this.rb = rb;
        this.kolicina = kolicina;
        this.prodajnaCena = prodajnaCena;
        this.prodajnaVrednost = prodajnaVrednost;
        this.racun = racun;
        this.pice = pice;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getRb() {
        return rb;
    }

    public void setRb(Integer rb) {
        this.rb = rb;
    }

    public Integer getKolicina() {
        return kolicina;
    }

    public void setKolicina(Integer kolicina) {
        this.kolicina = kolicina;
    }

    public Double getProdajnaCena() {
        return prodajnaCena;
    }

    public void setProdajnaCena(Double prodajnaCena) {
        this.prodajnaCena = prodajnaCena;
    }

    public Double getProdajnaVrednost() {
        return prodajnaVrednost;
    }

    public void setProdajnaVrednost(Double prodajnaVrednost) {
        this.prodajnaVrednost = prodajnaVrednost;
    }

    public Racun getRacun() {
        return racun;
    }

    public void setRacun(Racun racun) {
        this.racun = racun;
    }

    public Pice getPice() {
        return pice;
    }

    public void setPice(Pice pice) {
        this.pice = pice;
    }
}
