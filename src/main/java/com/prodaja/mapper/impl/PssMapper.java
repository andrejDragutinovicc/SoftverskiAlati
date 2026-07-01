package com.prodaja.mapper.impl;

import com.prodaja.dto.impl.PssDto;
import com.prodaja.entity.impl.Pss;
import com.prodaja.mapper.DtoEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class PssMapper implements DtoEntityMapper<PssDto, Pss> {

    @Override
    public PssDto toDto(Pss e) {
        Long prodavacId = e.getProdavac() != null ? e.getProdavac().getId() : null;
        Long strucnaSpremaId = e.getStrucnaSprema() != null ? e.getStrucnaSprema().getId() : null;
        return new PssDto(e.getId(), e.getDatum(), prodavacId, strucnaSpremaId);
    }

    @Override
    public Pss toEntity(PssDto t) {
        Pss p = new Pss();
        p.setId(t.getId());
        p.setDatum(t.getDatum());
        return p;
    }
}
