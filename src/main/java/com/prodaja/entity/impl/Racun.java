package com.prodaja.entity.impl;

import com.prodaja.entity.MyEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.List;


/**
 * Predstavlja Racun koji izdaje prodavac kupcu.
 *
 * Svaki racun ima datum, ukupan iznos, prodavca koji ga je izdao,
 * kupca kome je dodeljen i listu stavki.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
@Entity
@Table(name = "racun")
public class Racun implements MyEntity {

    /**
     * Id racuna kao Long
     *
     * Sam se generise ne unosi se
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Datum izdavanja racuna kao LocalDate
     *
     * Ne sme da bude null i ne moze biti u buducnosti
     */
    @Column(nullable = false)
    private LocalDate datum;

    /**
     * Ukupan iznos racuna kao Double
     *
     * Ako je unet, ne sme biti negativan
     */
    private Double ukupanIznos;

    /**
     * Veza vise prema jedan,
     * Jedan prodavac moze izdati vise racuna
     */
    @ManyToOne
    @JoinColumn(name = "prodavac_id")
    private Prodavac prodavac;

    /**
     * Veza vise prema jedan,
     * Jednom kupcu moze biti dodeljeno vise racuna
     */
    @ManyToOne
    @JoinColumn(name = "kupac_id")
    private Kupac kupac;

    /**
     * Veza jedan prema vise,
     * Svaki racun moze imati jednu ili vise stavki
     */
    @OneToMany(mappedBy = "racun", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<StavkaRacuna> stavke;


    /**
     * Kreira objekat klase Racun i postavlja sve vrednosti na null
     */
    public Racun() {
    }

    /**
     * Kreira objekat klase Racun koji ima unete sve atribute
     *
     * @param id id racuna koji se pamti u bazi
     * @param datum datum izdavanja racuna, ne sme biti null niti u buducnosti
     * @param ukupanIznos ukupan iznos racuna, ako je unet ne sme biti negativan
     * @param prodavac prodavac koji je izdao racun, ne sme biti null
     * @param kupac kupac kome je racun dodeljen, ne sme biti null
     *
     * @throws java.lang.NullPointerException ako je uneti datum, prodavac ili kupac null.
     * @throws java.lang.IllegalArgumentException ako je datum u buducnosti ili ako je ukupan
     * iznos negativan.
     */
    public Racun(Long id, LocalDate datum, Double ukupanIznos, Prodavac prodavac, Kupac kupac) {
        setId(id);
        setDatum(datum);
        setUkupanIznos(ukupanIznos);
        setProdavac(prodavac);
        setKupac(kupac);
    }

    /**
     * Pravi objekat klase Racun, id postavlja na zadatu vrednost
     * a ostale vrednosti na null
     *
     * @param id id racuna
     */
    public Racun(Long id) {
        setId(id);
    }

    /**
     * Vraca id racuna
     *
     * @return Id racuna kao Long
     */
    public Long getId() {
        return id;
    }

    /**
     * Postavlja id racuna na unetu vrednost
     *
     * @param id id racuna kao Long
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Vraca datum izdavanja racuna kao LocalDate
     *
     * @return Datum izdavanja racuna kao LocalDate
     */
    public LocalDate getDatum() {
        return datum;
    }

    /**
     * Postavlja datum izdavanja racuna na unetu vrednost
     *
     * @param datum novi datum izdavanja, ne sme biti null niti u buducnosti
     *
     * @throws java.lang.NullPointerException ako je uneti datum null.
     * @throws java.lang.IllegalArgumentException ako je uneti datum u buducnosti.
     */
    public void setDatum(LocalDate datum) {
        if (datum == null) {
            throw new NullPointerException("Datum racuna ne sme biti null");
        }
        if (datum.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Datum racuna ne moze biti u buducnosti");
        }
        this.datum = datum;
    }

    /**
     * Vraca ukupan iznos racuna kao Double
     *
     * @return Ukupan iznos racuna kao Double
     */
    public Double getUkupanIznos() {
        return ukupanIznos;
    }

    /**
     * Postavlja ukupan iznos racuna na unetu vrednost
     *
     * Ukupan iznos nije obavezan pa sme biti null, ali ako je unet ne sme biti negativan.
     *
     * @param ukupanIznos novi ukupan iznos racuna kao Double
     *
     * @throws java.lang.IllegalArgumentException ako je uneti ukupan iznos negativan.
     */
    public void setUkupanIznos(Double ukupanIznos) {
        if (ukupanIznos != null && ukupanIznos < 0) {
            throw new IllegalArgumentException("Ukupan iznos ne sme biti negativan");
        }
        this.ukupanIznos = ukupanIznos;
    }

    /**
     * Vraca prodavca koji je izdao racun
     *
     * @return Prodavac kao objekat klase Prodavac
     */
    public Prodavac getProdavac() {
        return prodavac;
    }

    /**
     * Postavlja prodavca koji je izdao racun
     *
     * @param prodavac objekat klase Prodavac koji je izdao racun, ne sme biti null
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
     * Vraca kupca kome je racun dodeljen
     *
     * @return Kupac kao objekat klase Kupac
     */
    public Kupac getKupac() {
        return kupac;
    }

    /**
     * Postavlja kupca kome je racun dodeljen
     *
     * @param kupac objekat klase Kupac kome je racun dodeljen, ne sme biti null
     *
     * @throws java.lang.NullPointerException ako je uneti kupac null.
     */
    public void setKupac(Kupac kupac) {
        if (kupac == null) {
            throw new NullPointerException("Kupac ne sme biti null");
        }
        this.kupac = kupac;
    }

    /**
     * Vraca listu stavki racuna
     *
     * @return Lista objekata klase StavkaRacuna koje pripadaju racunu
     */
    public List<StavkaRacuna> getStavke() {
        return stavke;
    }

    /**
     * Postavlja listu stavki racuna
     *
     * @param stavke Lista objekata klase StavkaRacuna koje pripadaju racunu
     */
    public void setStavke(List<StavkaRacuna> stavke) {
        this.stavke = stavke;
    }
}
