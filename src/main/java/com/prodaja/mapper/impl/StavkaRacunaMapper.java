package com.prodaja.mapper.impl;

import com.prodaja.dto.impl.StavkaRacunaDto;
import com.prodaja.entity.impl.StavkaRacuna;
import com.prodaja.mapper.DtoEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class StavkaRacunaMapper implements DtoEntityMapper<StavkaRacunaDto, StavkaRacuna> {

    @Override
    public StavkaRacunaDto toDto(StavkaRacuna e) {
        Long racunId = e.getRacun() != null ? e.getRacun().getId() : null;
        Long piceId = e.getPice() != null ? e.getPice().getId() : null;
        return new StavkaRacunaDto(e.getId(), e.getRb(), e.getKolicina(), e.getProdajnaCena(),
                e.getProdajnaVrednost(), racunId, piceId);
    }

    @Override
    public StavkaRacuna toEntity(StavkaRacunaDto t) {
        StavkaRacuna s = new StavkaRacuna();
        s.setId(t.getId());
        s.setRb(t.getRb());
        s.setKolicina(t.getKolicina());
        s.setProdajnaCena(t.getProdajnaCena());
        s.setProdajnaVrednost(t.getProdajnaVrednost());
        return s;
    }
}
