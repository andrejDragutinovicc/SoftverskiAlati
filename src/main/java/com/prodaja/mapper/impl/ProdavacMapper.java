package com.prodaja.mapper.impl;

import com.prodaja.dto.impl.ProdavacDto;
import com.prodaja.entity.impl.Prodavac;
import com.prodaja.mapper.DtoEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class ProdavacMapper implements DtoEntityMapper<ProdavacDto, Prodavac> {

    @Override
    public ProdavacDto toDto(Prodavac e) {
        return new ProdavacDto(e.getId(), e.getIme(), e.getPrezime(),
                e.getKorisnickoIme(), e.getSifra(), e.getPlata());
    }

    @Override
    public Prodavac toEntity(ProdavacDto t) {
        return new Prodavac(t.getId(), t.getIme(), t.getPrezime(),
                t.getKorisnickoIme(), t.getSifra(), t.getPlata());
    }
}
