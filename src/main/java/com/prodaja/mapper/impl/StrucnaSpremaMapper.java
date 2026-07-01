package com.prodaja.mapper.impl;

import com.prodaja.dto.impl.StrucnaSpremaDto;
import com.prodaja.entity.impl.StrucnaSprema;
import com.prodaja.mapper.DtoEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class StrucnaSpremaMapper implements DtoEntityMapper<StrucnaSpremaDto, StrucnaSprema> {

    @Override
    public StrucnaSpremaDto toDto(StrucnaSprema e) {
        return new StrucnaSpremaDto(e.getId(), e.getNaziv(), e.getSertifikat());
    }

    @Override
    public StrucnaSprema toEntity(StrucnaSpremaDto t) {
        return new StrucnaSprema(t.getId(), t.getNaziv(), t.getSertifikat());
    }
}
