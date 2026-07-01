package com.prodaja.dto.impl;

import com.prodaja.dto.Dto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class StavkaRacunaDto implements Dto {

    private Long id;

    @NotNull(message = "Redni broj je obavezan")
    @Positive(message = "Redni broj mora biti pozitivan")
    private Integer rb;

    @NotNull(message = "Kolicina je obavezna")
    @Positive(message = "Kolicina mora biti pozitivan broj")
    private Integer kolicina;

    @NotNull(message = "Prodajna cena je obavezna")
    @Positive(message = "Prodajna cena mora biti pozitivna")
    private Double prodajnaCena;

    @PositiveOrZero(message = "Prodajna vrednost ne sme biti negativna")
    private Double prodajnaVrednost;

    @NotNull(message = "Racun je obavezan")
    private Long racunId;

    @NotNull(message = "Pice je obavezno")
    private Long piceId;

    public StavkaRacunaDto() {
    }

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

    public Long getRacunId() {
        return racunId;
    }

    public void setRacunId(Long racunId) {
        this.racunId = racunId;
    }

    public Long getPiceId() {
        return piceId;
    }

    public void setPiceId(Long piceId) {
        this.piceId = piceId;
    }
}
