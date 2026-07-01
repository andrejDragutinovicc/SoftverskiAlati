package com.prodaja.dto.impl;

import com.prodaja.dto.Dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;


/**
 * Apstraktni DTO objekat za klasu Kupac.
 *
 * Sadrzi zajednicke atribute za PravnoLiceDto i FizickoLiceDto
 * i sluzi za prenos podataka o kupcu kroz REST sloj.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
public abstract class KupacDto implements Dto {

    /**
     * Id kupca kao Long
     */
    private Long id;

    /**
     * Ime kupca kao String
     *
     * Ne sme biti prazno i ne sme biti duze od 50 karaktera
     */
    @NotBlank(message = "Ime kupca je obavezno")
    @Size(max = 50, message = "Ime kupca moze imati najvise 50 karaktera")
    private String ime;

    /**
     * Prezime kupca kao String
     *
     * Ne sme biti prazno i ne sme biti duze od 50 karaktera
     */
    @NotBlank(message = "Prezime kupca je obavezno")
    @Size(max = 50, message = "Prezime kupca moze imati najvise 50 karaktera")
    private String prezime;

    /**
     * Broj telefona kupca kao String
     *
     * Moze sadrzati cifre, plus, zagrade, crticu i razmak,
     * ukupne duzine izmedju 6 i 20 karaktera
     */
    @Pattern(regexp = "^[0-9+()\\-\\s]{6,20}$", message = "Broj telefona nije validan")
    private String brojTelefona;

    /**
     * Id grada iz koga je kupac kao Long
     */
    private Long gradId;


    /**
     * Kreira objekat klase KupacDto i postavlja sve vrednosti na null
     */
    protected KupacDto() {
    }

    /**
     * Kreira objekat klase KupacDto koji ima unete zajednicke atribute
     *
     * @param id , id kupca
     * @param ime , ime kupca ne sme biti prazno i ne sme biti duze od 50 karaktera
     * @param prezime , prezime kupca ne sme biti prazno i ne sme biti duze od 50 karaktera
     * @param brojTelefona , broj telefona kupca
     * @param gradId , id grada iz koga je kupac
     */
    protected KupacDto(Long id, String ime, String prezime, String brojTelefona, Long gradId) {
        this.id = id;
        this.ime = ime;
        this.prezime = prezime;
        this.brojTelefona = brojTelefona;
        this.gradId = gradId;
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
     * @param id kupca kao Long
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
     * @param ime , novo ime kupca kao String
     */
    public void setIme(String ime) {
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
     * @param prezime , novo prezime kupca kao String
     */
    public void setPrezime(String prezime) {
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
     * @param brojTelefona , novi broj telefona kupca kao String
     */
    public void setBrojTelefona(String brojTelefona) {
        this.brojTelefona = brojTelefona;
    }

    /**
     * Vraca id grada iz koga je kupac
     *
     * @return Id grada kao Long
     */
    public Long getGradId() {
        return gradId;
    }

    /**
     * Postavlja id grada iz koga je kupac na unetu vrednost
     *
     * @param gradId , novi id grada kao Long
     */
    public void setGradId(Long gradId) {
        this.gradId = gradId;
    }
}
