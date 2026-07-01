package com.prodaja.service;

import com.prodaja.dto.impl.RacunDto;
import com.prodaja.entity.impl.Racun;
import com.prodaja.mapper.impl.RacunMapper;
import com.prodaja.repository.impl.KupacRepository;
import com.prodaja.repository.impl.ProdavacRepository;
import com.prodaja.repository.impl.RacunRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class RacunServis {

    private final RacunRepository repository;
    private final RacunMapper mapper;
    private final ProdavacRepository prodavacRepository;
    private final KupacRepository kupacRepository;

    public RacunServis(RacunRepository repository, RacunMapper mapper,
                       ProdavacRepository prodavacRepository, KupacRepository kupacRepository) {
        this.repository = repository;
        this.mapper = mapper;
        this.prodavacRepository = prodavacRepository;
        this.kupacRepository = kupacRepository;
    }

    public List<RacunDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public RacunDto findById(Long id) throws Exception {
        return mapper.toDto(repository.findById(id));
    }

    public RacunDto create(RacunDto dto) throws Exception {
        Racun r = mapper.toEntity(dto);
        r.setId(null);
        povezi(r, dto);
        repository.save(r);
        return mapper.toDto(r);
    }

    public RacunDto update(RacunDto dto) throws Exception {
        Racun r = mapper.toEntity(dto);
        povezi(r, dto);
        repository.save(r);
        return mapper.toDto(r);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    private void povezi(Racun r, RacunDto dto) throws Exception {
        if (dto.getProdavacId() != null) {
            r.setProdavac(prodavacRepository.findById(dto.getProdavacId()));
        }
        if (dto.getKupacId() != null) {
            r.setKupac(kupacRepository.findById(dto.getKupacId()));
        }
    }
}
