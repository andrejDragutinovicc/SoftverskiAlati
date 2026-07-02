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
     * Ne sme da bude null, prazno i duze od 50 karaktera
     */
    @Column(nullable = false, length = 50)
    private String ime;

    /**
     * Prezime kupca kao String
     *
     * Ne sme da bude null, prazno i duze od 50 karaktera
     */
    @Column(nullable = false, length = 50)
    private String prezime;

    /**
     * Broj telefona kupca kao String
     *
     * Ako je unet, mora imati izmedju 6 i 20 karaktera i sme sadrzati samo
     * cifre, plus, zagrade, crticu i razmak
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
     * @param id id kupca koji se pamti u bazi
     * @param ime ime kupca, ne sme biti null, prazno niti duze od 50 karaktera
     * @param prezime prezime kupca, ne sme biti null, prazno niti duze od 50 karaktera
     * @param brojTelefona broj telefona kupca, ako je unet mora imati izmedju 6 i 20 karaktera
     * @param grad grad iz koga je kupac
     *
     * @throws java.lang.NullPointerException ako je uneto ime ili prezime null.
     * @throws java.lang.IllegalArgumentException ako je ime ili prezime prazno ili duze od
     * 50 karaktera, ili ako uneti broj telefona nije u ispravnom formatu.
     */
    protected Kupac(Long id, String ime, String prezime, String brojTelefona, Grad grad) {
        setId(id);
        setIme(ime);
        setPrezime(prezime);
        setBrojTelefona(brojTelefona);
        setGrad(grad);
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
     * @param id id kupca kao Long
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
     * @param ime novo ime kupca, ne sme biti null, prazno niti duze od 50 karaktera
     *
     * @throws java.lang.NullPointerException ako je uneto ime null.
     * @throws java.lang.IllegalArgumentException ako je uneto ime prazno ili duze od 50 karaktera.
     */
    public void setIme(String ime) {
        if (ime == null) {
            throw new NullPointerException("Ime kupca ne sme biti null");
        }
        if (ime.isBlank()) {
            throw new IllegalArgumentException("Ime kupca ne sme biti prazno");
        }
        if (ime.length() > 50) {
            throw new IllegalArgumentException("Ime kupca ne sme biti duze od 50 karaktera");
        }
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
     * @param prezime novo prezime kupca, ne sme biti null, prazno niti duze od 50 karaktera
     *
     * @throws java.lang.NullPointerException ako je uneto prezime null.
     * @throws java.lang.IllegalArgumentException ako je uneto prezime prazno ili duze od 50 karaktera.
     */
    public void setPrezime(String prezime) {
        if (prezime == null) {
            throw new NullPointerException("Prezime kupca ne sme biti null");
        }
        if (prezime.isBlank()) {
            throw new IllegalArgumentException("Prezime kupca ne sme biti prazno");
        }
        if (prezime.length() > 50) {
            throw new IllegalArgumentException("Prezime kupca ne sme biti duze od 50 karaktera");
        }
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
     * Broj telefona nije obavezan pa sme biti null, ali ako je unet mora imati
     * izmedju 6 i 20 karaktera i sme sadrzati samo cifre, plus, zagrade, crticu i razmak.
     *
     * @param brojTelefona novi broj telefona kupca kao String
     *
     * @throws java.lang.IllegalArgumentException ako uneti broj telefona nije u ispravnom formatu.
     */
    public void setBrojTelefona(String brojTelefona) {
        if (brojTelefona != null && !brojTelefona.matches("[0-9+()\\-\\s]{6,20}")) {
            throw new IllegalArgumentException("Broj telefona nije u ispravnom formatu");
        }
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
     * @param grad objekat klase Grad iz koga je kupac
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
     * @param racuni Lista objekata klase Racun koji pripadaju kupcu
     */
    public void setRacuni(List<Racun> racuni) {
        this.racuni = racuni;
    }
}
