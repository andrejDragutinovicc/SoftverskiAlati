package com.prodaja.service;

import com.prodaja.dto.impl.StavkaRacunaDto;
import com.prodaja.entity.impl.StavkaRacuna;
import com.prodaja.mapper.impl.StavkaRacunaMapper;
import com.prodaja.repository.impl.PiceRepository;
import com.prodaja.repository.impl.RacunRepository;
import com.prodaja.repository.impl.StavkaRacunaRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class StavkaRacunaServis {

    private final StavkaRacunaRepository repository;
    private final StavkaRacunaMapper mapper;
    private final RacunRepository racunRepository;
    private final PiceRepository piceRepository;

    public StavkaRacunaServis(StavkaRacunaRepository repository, StavkaRacunaMapper mapper,
                              RacunRepository racunRepository, PiceRepository piceRepository) {
        this.repository = repository;
        this.mapper = mapper;
        this.racunRepository = racunRepository;
        this.piceRepository = piceRepository;
    }

    public List<StavkaRacunaDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public StavkaRacunaDto findById(Long id) throws Exception {
        return mapper.toDto(repository.findById(id));
    }

    public StavkaRacunaDto create(StavkaRacunaDto dto) throws Exception {
        StavkaRacuna s = mapper.toEntity(dto);
        s.setId(null);
        povezi(s, dto);
        repository.save(s);
        return mapper.toDto(s);
    }

    public StavkaRacunaDto update(StavkaRacunaDto dto) throws Exception {
        StavkaRacuna s = mapper.toEntity(dto);
        povezi(s, dto);
        repository.save(s);
        return mapper.toDto(s);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    private void povezi(StavkaRacuna s, StavkaRacunaDto dto) throws Exception {
        if (dto.getRacunId() != null) {
            s.setRacun(racunRepository.findById(dto.getRacunId()));
        }
        if (dto.getPiceId() != null) {
            s.setPice(piceRepository.findById(dto.getPiceId()));
        }
        if (s.getProdajnaCena() != null && s.getKolicina() != null) {
            s.setProdajnaVrednost(s.getProdajnaCena() * s.getKolicina());
        }
    }
}
