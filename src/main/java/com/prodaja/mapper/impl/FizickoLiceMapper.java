package com.prodaja.mapper.impl;

import com.prodaja.dto.impl.FizickoLiceDto;
import com.prodaja.entity.impl.FizickoLice;
import com.prodaja.mapper.DtoEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class FizickoLiceMapper implements DtoEntityMapper<FizickoLiceDto, FizickoLice> {

    @Override
    public FizickoLiceDto toDto(FizickoLice e) {
        Long gradId = e.getGrad() != null ? e.getGrad().getId() : null;
        return new FizickoLiceDto(e.getId(), e.getIme(), e.getPrezime(), e.getBrojTelefona(),
                gradId, e.getJmbg());
    }

    @Override
    public FizickoLice toEntity(FizickoLiceDto t) {
        FizickoLice fl = new FizickoLice();
        fl.setId(t.getId());
        fl.setIme(t.getIme());
        fl.setPrezime(t.getPrezime());
        fl.setBrojTelefona(t.getBrojTelefona());
        fl.setJmbg(t.getJmbg());
        return fl;
    }
}
