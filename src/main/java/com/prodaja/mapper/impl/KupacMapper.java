package com.prodaja.mapper.impl;

import com.prodaja.dto.impl.KupacDto;
import com.prodaja.entity.impl.FizickoLice;
import com.prodaja.entity.impl.Kupac;
import com.prodaja.entity.impl.PravnoLice;
import org.springframework.stereotype.Component;

@Component
public class KupacMapper {

    private final PravnoLiceMapper pravnoLiceMapper;
    private final FizickoLiceMapper fizickoLiceMapper;

    public KupacMapper(PravnoLiceMapper pravnoLiceMapper, FizickoLiceMapper fizickoLiceMapper) {
        this.pravnoLiceMapper = pravnoLiceMapper;
        this.fizickoLiceMapper = fizickoLiceMapper;
    }

    public KupacDto toDto(Kupac k) {
        if (k instanceof PravnoLice pl) {
            return pravnoLiceMapper.toDto(pl);
        }
        return fizickoLiceMapper.toDto((FizickoLice) k);
    }
}
