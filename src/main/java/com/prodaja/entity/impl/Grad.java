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
 * Predstavlja grad Kupca.
 * 
 * Svaki grad ima naziv.
 * 
 * @author Andrej Dragutinovic
 * @version 1.0
 */
@Entity
@Table(name = "grad")
public class Grad implements MyEntity {

	
	/**
	 * Id grada kao int
	 * 
	 * Sam se generise ne unosi se
	 */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Naziv grada kao string
     * 
     * Ne sme da bude null i duzi od 100 karaktera
     */
    @Column(nullable = false, length = 100)
    private String naziv;

    /**
     * Veza jedan prema vise, 
     * Svaki grad moze imati jednog ili vise kupaca
     */
    @OneToMany(mappedBy = "grad")
    private List<Kupac> kupci;

    
    /**
     * Kreira objekat klase Grad i postavlja sve vrednosti na null
     */
    public Grad() {
    }
/**
 * Kreira objekat klase Grad koji ima unet id i naziv
 * 
 * 
 * @param id , id autora koji se pamti u bazi
 * @param naziv , naziv grada ne sme biti null i ne sme biti duzi od 100 karaktera 
 * */
    public Grad(Long id, String naziv) {
        this.id = id;
        this.naziv = naziv;
    }

    /**
     * Pravi objekat klase Grad, id postavlja na zadatu vrednost
     * a naziv na null
     * 
     * @param id, id grada
     */
    public Grad(Long id) {
        this.id = id;
    }
/**
 * Vraca id grada
 * 
 * @return Id grada kao Long
 */
    public Long getId() {
        return id;
    }
/**
 * Postavlja id grada na unetu vrednost
 * @param id grada kao Long
 */
    public void setId(Long id) {
        this.id = id;
    }
/**
 * Vraca Naziv grada kao String
 * 
 * @return Naziv grada kao String
 */
    public String getNaziv() {
        return naziv;
    }
/**
 * Postavlja Naziv grada na unetu vrednost
 * 
 * @param naziv, novi naziv grada kao String
 */
    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }
/**
 * Vraca Listu objekata klase Kupac koja predstavlja sve Kupce iz tog grada
 * 
 * @return Lista kupaca iz trenutnog grada
 */
    public List<Kupac> getKupci() {
        return kupci;
    }
/**
 * Postavlja Listu kupaca iz Grada
 * 
 * @param kupci, Lista objekata klase Kupac koji su iz datog grada
 */
    public void setKupci(List<Kupac> kupci) {
        this.kupci = kupci;
    }
}
