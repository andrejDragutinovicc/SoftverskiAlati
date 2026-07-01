package com.prodaja.mapper.impl;

import com.prodaja.dto.impl.RacunDto;
import com.prodaja.entity.impl.Racun;
import com.prodaja.mapper.DtoEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class RacunMapper implements DtoEntityMapper<RacunDto, Racun> {

    @Override
    public RacunDto toDto(Racun e) {
        Long prodavacId = e.getProdavac() != null ? e.getProdavac().getId() : null;
        Long kupacId = e.getKupac() != null ? e.getKupac().getId() : null;
        return new RacunDto(e.getId(), e.getDatum(), e.getUkupanIznos(), prodavacId, kupacId);
    }

    @Override
    public Racun toEntity(RacunDto t) {
        Racun r = new Racun();
        r.setId(t.getId());
        r.setDatum(t.getDatum());
        r.setUkupanIznos(t.getUkupanIznos());
        return r;
    }
}
