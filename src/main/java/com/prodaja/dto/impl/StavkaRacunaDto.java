package com.prodaja.dto.impl;

import com.prodaja.dto.Dto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;


/**
 * DTO objekat za klasu StavkaRacuna.
 *
 * Sluzi za prenos podataka o stavci racuna kroz REST sloj.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
public class StavkaRacunaDto implements Dto {

    /**
     * Id stavke kao Long
     */
    private Long id;

    /**
     * Redni broj stavke na racunu kao Integer
     *
     * Ne sme biti null i mora biti pozitivan
     */
    @NotNull(message = "Redni broj je obavezan")
    @Positive(message = "Redni broj mora biti pozitivan")
    private Integer rb;

    /**
     * Kolicina prodatog pica kao Integer
     *
     * Ne sme biti null i mora biti pozitivan broj
     */
    @NotNull(message = "Kolicina je obavezna")
    @Positive(message = "Kolicina mora biti pozitivan broj")
    private Integer kolicina;

    /**
     * Prodajna cena po jedinici kao Double
     *
     * Ne sme biti null i mora biti pozitivna
     */
    @NotNull(message = "Prodajna cena je obavezna")
    @Positive(message = "Prodajna cena mora biti pozitivna")
    private Double prodajnaCena;

    /**
     * Prodajna vrednost stavke kao Double
     *
     * Ne sme biti negativna, racuna se kao kolicina puta prodajna cena
     */
    @PositiveOrZero(message = "Prodajna vrednost ne sme biti negativna")
    private Double prodajnaVrednost;

    /**
     * Id racuna kome stavka pripada kao Long
     *
     * Ne sme biti null
     */
    @NotNull(message = "Racun je obavezan")
    private Long racunId;

    /**
     * Id pica na koje se stavka odnosi kao Long
     *
     * Ne sme biti null
     */
    @NotNull(message = "Pice je obavezno")
    private Long piceId;


    /**
     * Kreira objekat klase StavkaRacunaDto i postavlja sve vrednosti na null
     */
    public StavkaRacunaDto() {
    }

    /**
     * Kreira objekat klase StavkaRacunaDto koji ima unete sve atribute
     *
     * @param id , id stavke
     * @param rb , redni broj stavke koji mora biti pozitivan
     * @param kolicina , kolicina prodatog pica koja mora biti pozitivan broj
     * @param prodajnaCena , prodajna cena po jedinici koja mora biti pozitivna
     * @param prodajnaVrednost , prodajna vrednost stavke koja ne sme biti negativna
     * @param racunId , id racuna kome stavka pripada ne sme biti null
     * @param piceId , id pica na koje se stavka odnosi ne sme biti null
     */
    public StavkaRacunaDto(Long id, Integer rb, Integer kolicina, Double prodajnaCena,
                           Double prodajnaVrednost, Long racunId, Long piceId) {
        this.id = id;
        this.rb = rb;
        this.kolicina = kolicina;
        this.prodajnaCena = prodajnaCena;
        this.prodajnaVrednost = prodajnaVrednost;
        this.racunId = racunId;
        this.piceId = piceId;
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
     * Vraca id racuna kome stavka pripada
     *
     * @return Id racuna kao Long
     */
    public Long getRacunId() {
        return racunId;
    }

    /**
     * Postavlja id racuna kome stavka pripada na unetu vrednost
     *
     * @param racunId , novi id racuna kao Long
     */
    public void setRacunId(Long racunId) {
        this.racunId = racunId;
    }

    /**
     * Vraca id pica na koje se stavka odnosi
     *
     * @return Id pica kao Long
     */
    public Long getPiceId() {
        return piceId;
    }

    /**
     * Postavlja id pica na koje se stavka odnosi na unetu vrednost
     *
     * @param piceId , novi id pica kao Long
     */
    public void setPiceId(Long piceId) {
        this.piceId = piceId;
    }
}
