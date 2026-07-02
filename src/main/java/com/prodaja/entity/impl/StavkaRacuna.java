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
     *
     * Ne sme da bude null i mora biti pozitivan
     */
    private Integer rb;

    /**
     * Kolicina prodatog pica kao Integer
     *
     * Ne sme da bude null i mora biti pozitivan broj
     */
    private Integer kolicina;

    /**
     * Prodajna cena po jedinici kao Double
     *
     * Ne sme da bude null i mora biti pozitivna
     */
    private Double prodajnaCena;

    /**
     * Prodajna vrednost stavke kao Double
     *
     * Ako je uneta, ne sme biti negativna, racuna se kao kolicina puta prodajna cena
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
     * @param id id stavke koji se pamti u bazi
     * @param rb redni broj stavke, ne sme biti null i mora biti pozitivan
     * @param kolicina kolicina prodatog pica, ne sme biti null i mora biti pozitivan broj
     * @param prodajnaCena prodajna cena po jedinici, ne sme biti null i mora biti pozitivna
     * @param prodajnaVrednost prodajna vrednost stavke, ako je uneta ne sme biti negativna
     * @param racun racun kome stavka pripada, ne sme biti null
     * @param pice pice na koje se stavka odnosi, ne sme biti null
     *
     * @throws java.lang.NullPointerException ako je uneti redni broj, kolicina, prodajna cena,
     * racun ili pice null.
     * @throws java.lang.IllegalArgumentException ako redni broj, kolicina ili prodajna cena nisu
     * pozitivni, ili ako je prodajna vrednost negativna.
     */
    public StavkaRacuna(Long id, Integer rb, Integer kolicina, Double prodajnaCena,
                        Double prodajnaVrednost, Racun racun, Pice pice) {
        setId(id);
        setRb(rb);
        setKolicina(kolicina);
        setProdajnaCena(prodajnaCena);
        setProdajnaVrednost(prodajnaVrednost);
        setRacun(racun);
        setPice(pice);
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
     * @param id id stavke kao Long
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
     * @param rb novi redni broj stavke, ne sme biti null i mora biti pozitivan
     *
     * @throws java.lang.NullPointerException ako je uneti redni broj null.
     * @throws java.lang.IllegalArgumentException ako uneti redni broj nije pozitivan.
     */
    public void setRb(Integer rb) {
        if (rb == null) {
            throw new NullPointerException("Redni broj ne sme biti null");
        }
        if (rb <= 0) {
            throw new IllegalArgumentException("Redni broj mora biti pozitivan");
        }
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
     * @param kolicina nova kolicina prodatog pica, ne sme biti null i mora biti pozitivan broj
     *
     * @throws java.lang.NullPointerException ako je uneta kolicina null.
     * @throws java.lang.IllegalArgumentException ako uneta kolicina nije pozitivan broj.
     */
    public void setKolicina(Integer kolicina) {
        if (kolicina == null) {
            throw new NullPointerException("Kolicina ne sme biti null");
        }
        if (kolicina <= 0) {
            throw new IllegalArgumentException("Kolicina mora biti pozitivan broj");
        }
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
     * @param prodajnaCena nova prodajna cena po jedinici, ne sme biti null i mora biti pozitivna
     *
     * @throws java.lang.NullPointerException ako je uneta prodajna cena null.
     * @throws java.lang.IllegalArgumentException ako uneta prodajna cena nije pozitivna.
     */
    public void setProdajnaCena(Double prodajnaCena) {
        if (prodajnaCena == null) {
            throw new NullPointerException("Prodajna cena ne sme biti null");
        }
        if (prodajnaCena <= 0) {
            throw new IllegalArgumentException("Prodajna cena mora biti pozitivna");
        }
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
     * Prodajna vrednost nije obavezna pa sme biti null, ali ako je uneta ne sme biti negativna.
     *
     * @param prodajnaVrednost nova prodajna vrednost stavke kao Double
     *
     * @throws java.lang.IllegalArgumentException ako je uneta prodajna vrednost negativna.
     */
    public void setProdajnaVrednost(Double prodajnaVrednost) {
        if (prodajnaVrednost != null && prodajnaVrednost < 0) {
            throw new IllegalArgumentException("Prodajna vrednost ne sme biti negativna");
        }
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
     * @param racun objekat klase Racun kome stavka pripada, ne sme biti null
     *
     * @throws java.lang.NullPointerException ako je uneti racun null.
     */
    public void setRacun(Racun racun) {
        if (racun == null) {
            throw new NullPointerException("Racun ne sme biti null");
        }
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
     * @param pice objekat klase Pice na koje se stavka odnosi, ne sme biti null
     *
     * @throws java.lang.NullPointerException ako je uneto pice null.
     */
    public void setPice(Pice pice) {
        if (pice == null) {
            throw new NullPointerException("Pice ne sme biti null");
        }
        this.pice = pice;
    }
}
