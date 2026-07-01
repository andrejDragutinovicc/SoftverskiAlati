package com.prodaja.mapper.impl;

import com.prodaja.dto.impl.GradDto;
import com.prodaja.entity.impl.Grad;
import com.prodaja.mapper.DtoEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class GradMapper implements DtoEntityMapper<GradDto, Grad> {

    @Override
    public GradDto toDto(Grad e) {
        return new GradDto(e.getId(), e.getNaziv());
    }

    @Override
    public Grad toEntity(GradDto t) {
        return new Grad(t.getId(), t.getNaziv());
    }
}
