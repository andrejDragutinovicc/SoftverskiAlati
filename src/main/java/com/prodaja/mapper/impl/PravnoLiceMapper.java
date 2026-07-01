package com.prodaja.mapper.impl;

import com.prodaja.dto.impl.PravnoLiceDto;
import com.prodaja.entity.impl.PravnoLice;
import com.prodaja.mapper.DtoEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class PravnoLiceMapper implements DtoEntityMapper<PravnoLiceDto, PravnoLice> {

    @Override
    public PravnoLiceDto toDto(PravnoLice e) {
        Long gradId = e.getGrad() != null ? e.getGrad().getId() : null;
        return new PravnoLiceDto(e.getId(), e.getIme(), e.getPrezime(), e.getBrojTelefona(),
                gradId, e.getPib(), e.getMaticniBroj(), e.getNazivFirme());
    }

    @Override
    public PravnoLice toEntity(PravnoLiceDto t) {
        PravnoLice pl = new PravnoLice();
        pl.setId(t.getId());
        pl.setIme(t.getIme());
        pl.setPrezime(t.getPrezime());
        pl.setBrojTelefona(t.getBrojTelefona());
        pl.setPib(t.getPib());
        pl.setMaticniBroj(t.getMaticniBroj());
        pl.setNazivFirme(t.getNazivFirme());
        return pl;
    }
}
