package com.prodaja.entity.impl;

import com.prodaja.entity.MyEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


/**
 * Predstavlja Stavku racuna (jedno pice na racunu).
 *
 * Svaka stavka ima redni broj, kolicinu, prodajnu cenu i prodajnu vrednost,
 * i vezana je za jedan racun i jedno pice.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
@Entity
@Table(name = "stavka_racuna")
public class StavkaRacuna implements MyEntity {

    /**
     * Id stavke kao Long
     *
     * Sam se generise ne unosi se
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Redni broj stavke na racunu kao Integer
     */
    private Integer rb;

    /**
     * Kolicina prodatog pica kao Integer
     */
    private Integer kolicina;

    /**
     * Prodajna cena po jedinici kao Double
     */
    private Double prodajnaCena;

    /**
     * Prodajna vrednost stavke kao Double
     *
     * Racuna se kao kolicina puta prodajna cena
     */
    private Double prodajnaVrednost;

    /**
     * Veza vise prema jedan,
     * Jedan racun moze imati vise stavki
     */
    @ManyToOne
    @JoinColumn(name = "racun_id")
    private Racun racun;

    /**
     * Veza vise prema jedan,
     * Jedno pice moze se naci u vise stavki
     */
    @ManyToOne
    @JoinColumn(name = "pice_id")
    private Pice pice;


    /**
     * Kreira objekat klase StavkaRacuna i postavlja sve vrednosti na null
     */
    public StavkaRacuna() {
    }

    /**
     * Kreira objekat klase StavkaRacuna koji ima unete sve atribute
     *
     * @param id , id stavke koji se pamti u bazi
     * @param rb , redni broj stavke na racunu kao Integer
     * @param kolicina , kolicina prodatog pica kao Integer
     * @param prodajnaCena , prodajna cena po jedinici kao Double
     * @param prodajnaVrednost , prodajna vrednost stavke kao Double
     * @param racun , racun kome stavka pripada
     * @param pice , pice na koje se stavka odnosi
     */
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

    /**
     * Vraca id stavke
     *
     * @return Id stavke kao Long
     */
    public Long getId() {
        return id;
    }

    /**
     * Postavlja id stavke na unetu vrednost
     *
     * @param id stavke kao Long
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Vraca redni broj stavke kao Integer
     *
     * @return Redni broj stavke kao Integer
     */
    public Integer getRb() {
        return rb;
    }

    /**
     * Postavlja redni broj stavke na unetu vrednost
     *
     * @param rb , novi redni broj stavke kao Integer
     */
    public void setRb(Integer rb) {
        this.rb = rb;
    }

    /**
     * Vraca kolicinu prodatog pica kao Integer
     *
     * @return Kolicina prodatog pica kao Integer
     */
    public Integer getKolicina() {
        return kolicina;
    }

    /**
     * Postavlja kolicinu prodatog pica na unetu vrednost
     *
     * @param kolicina , nova kolicina prodatog pica kao Integer
     */
    public void setKolicina(Integer kolicina) {
        this.kolicina = kolicina;
    }

    /**
     * Vraca prodajnu cenu po jedinici kao Double
     *
     * @return Prodajna cena po jedinici kao Double
     */
    public Double getProdajnaCena() {
        return prodajnaCena;
    }

    /**
     * Postavlja prodajnu cenu po jedinici na unetu vrednost
     *
     * @param prodajnaCena , nova prodajna cena po jedinici kao Double
     */
    public void setProdajnaCena(Double prodajnaCena) {
        this.prodajnaCena = prodajnaCena;
    }

    /**
     * Vraca prodajnu vrednost stavke kao Double
     *
     * @return Prodajna vrednost stavke kao Double
     */
    public Double getProdajnaVrednost() {
        return prodajnaVrednost;
    }

    /**
     * Postavlja prodajnu vrednost stavke na unetu vrednost
     *
     * @param prodajnaVrednost , nova prodajna vrednost stavke kao Double
     */
    public void setProdajnaVrednost(Double prodajnaVrednost) {
        this.prodajnaVrednost = prodajnaVrednost;
    }

    /**
     * Vraca racun kome stavka pripada
     *
     * @return Racun kao objekat klase Racun
     */
    public Racun getRacun() {
        return racun;
    }

    /**
     * Postavlja racun kome stavka pripada
     *
     * @param racun , objekat klase Racun kome stavka pripada
     */
    public void setRacun(Racun racun) {
        this.racun = racun;
    }

    /**
     * Vraca pice na koje se stavka odnosi
     *
     * @return Pice kao objekat klase Pice
     */
    public Pice getPice() {
        return pice;
    }

    /**
     * Postavlja pice na koje se stavka odnosi
     *
     * @param pice , objekat klase Pice na koje se stavka odnosi
     */
    public void setPice(Pice pice) {
        this.pice = pice;
    }
}
