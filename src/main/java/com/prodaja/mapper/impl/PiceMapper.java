package com.prodaja.mapper.impl;

import com.prodaja.dto.impl.PiceDto;
import com.prodaja.entity.impl.Pice;
import com.prodaja.mapper.DtoEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class PiceMapper implements DtoEntityMapper<PiceDto, Pice> {

    @Override
    public PiceDto toDto(Pice e) {
        return new PiceDto(e.getId(), e.getNaziv(), e.getCenaPice(), e.getRokTrajanja());
    }

    @Override
    public Pice toEntity(PiceDto t) {
        return new Pice(t.getId(), t.getNaziv(), t.getCenaPice(), t.getRokTrajanja());
    }
}
