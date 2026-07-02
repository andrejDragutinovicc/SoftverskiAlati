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
     * Ne sme da bude null, prazno i duze od 50 karaktera
     */
    @Column(nullable = false, length = 50)
    private String ime;

    /**
     * Prezime prodavca kao String
     *
     * Ne sme da bude null, prazno i duze od 50 karaktera
     */
    @Column(nullable = false, length = 50)
    private String prezime;

    /**
     * Korisnicko ime prodavca kao String
     *
     * Ne sme da bude null i mora imati izmedju 4 i 50 karaktera
     */
    @Column(nullable = false, length = 50)
    private String korisnickoIme;

    /**
     * Sifra prodavca kao String
     *
     * Ne sme da bude null i mora imati izmedju 6 i 100 karaktera
     */
    @Column(nullable = false, length = 100)
    private String sifra;

    /**
     * Plata prodavca kao Integer
     *
     * Ako je uneta, ne sme biti negativna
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
     * @param id id prodavca koji se pamti u bazi
     * @param ime ime prodavca, ne sme biti null, prazno niti duze od 50 karaktera
     * @param prezime prezime prodavca, ne sme biti null, prazno niti duze od 50 karaktera
     * @param korisnickoIme korisnicko ime, ne sme biti null i mora imati izmedju 4 i 50 karaktera
     * @param sifra sifra, ne sme biti null i mora imati izmedju 6 i 100 karaktera
     * @param plata plata prodavca, ako je uneta ne sme biti negativna
     *
     * @throws java.lang.NullPointerException ako je uneto ime, prezime, korisnicko ime ili sifra null.
     * @throws java.lang.IllegalArgumentException ako neki od tekstualnih atributa ne zadovoljava
     * ogranicenja duzine, ili ako je plata negativna.
     */
    public Prodavac(Long id, String ime, String prezime, String korisnickoIme, String sifra, Integer plata) {
        setId(id);
        setIme(ime);
        setPrezime(prezime);
        setKorisnickoIme(korisnickoIme);
        setSifra(sifra);
        setPlata(plata);
    }

    /**
     * Pravi objekat klase Prodavac, id postavlja na zadatu vrednost
     * a ostale vrednosti na null
     *
     * @param id id prodavca
     */
    public Prodavac(Long id) {
        setId(id);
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
     * @param id id prodavca kao Long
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
     * @param ime novo ime prodavca, ne sme biti null, prazno niti duze od 50 karaktera
     *
     * @throws java.lang.NullPointerException ako je uneto ime null.
     * @throws java.lang.IllegalArgumentException ako je uneto ime prazno ili duze od 50 karaktera.
     */
    public void setIme(String ime) {
        if (ime == null) {
            throw new NullPointerException("Ime prodavca ne sme biti null");
        }
        if (ime.isBlank()) {
            throw new IllegalArgumentException("Ime prodavca ne sme biti prazno");
        }
        if (ime.length() > 50) {
            throw new IllegalArgumentException("Ime prodavca ne sme biti duze od 50 karaktera");
        }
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
     * @param prezime novo prezime prodavca, ne sme biti null, prazno niti duze od 50 karaktera
     *
     * @throws java.lang.NullPointerException ako je uneto prezime null.
     * @throws java.lang.IllegalArgumentException ako je uneto prezime prazno ili duze od 50 karaktera.
     */
    public void setPrezime(String prezime) {
        if (prezime == null) {
            throw new NullPointerException("Prezime prodavca ne sme biti null");
        }
        if (prezime.isBlank()) {
            throw new IllegalArgumentException("Prezime prodavca ne sme biti prazno");
        }
        if (prezime.length() > 50) {
            throw new IllegalArgumentException("Prezime prodavca ne sme biti duze od 50 karaktera");
        }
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
     * @param korisnickoIme novo korisnicko ime, ne sme biti null i mora imati izmedju 4 i 50 karaktera
     *
     * @throws java.lang.NullPointerException ako je uneto korisnicko ime null.
     * @throws java.lang.IllegalArgumentException ako uneto korisnicko ime ima manje od 4 ili vise
     * od 50 karaktera.
     */
    public void setKorisnickoIme(String korisnickoIme) {
        if (korisnickoIme == null) {
            throw new NullPointerException("Korisnicko ime ne sme biti null");
        }
        if (korisnickoIme.length() < 4) {
            throw new IllegalArgumentException("Korisnicko ime mora imati najmanje 4 karaktera");
        }
        if (korisnickoIme.length() > 50) {
            throw new IllegalArgumentException("Korisnicko ime ne sme biti duze od 50 karaktera");
        }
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
     * @param sifra nova sifra, ne sme biti null i mora imati izmedju 6 i 100 karaktera
     *
     * @throws java.lang.NullPointerException ako je uneta sifra null.
     * @throws java.lang.IllegalArgumentException ako uneta sifra ima manje od 6 ili vise
     * od 100 karaktera.
     */
    public void setSifra(String sifra) {
        if (sifra == null) {
            throw new NullPointerException("Sifra ne sme biti null");
        }
        if (sifra.length() < 6) {
            throw new IllegalArgumentException("Sifra mora imati najmanje 6 karaktera");
        }
        if (sifra.length() > 100) {
            throw new IllegalArgumentException("Sifra ne sme biti duza od 100 karaktera");
        }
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
     * Plata nije obavezna pa sme biti null, ali ako je uneta ne sme biti negativna.
     *
     * @param plata nova plata prodavca kao Integer
     *
     * @throws java.lang.IllegalArgumentException ako je uneta plata negativna.
     */
    public void setPlata(Integer plata) {
        if (plata != null && plata < 0) {
            throw new IllegalArgumentException("Plata ne sme biti negativna");
        }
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
     * @param racuni Lista objekata klase Racun koje je prodavac izdao
     */
    public void setRacuni(List<Racun> racuni) {
        this.racuni = racuni;
    }
}
