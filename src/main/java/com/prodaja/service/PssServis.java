package com.prodaja.service;

import com.prodaja.dto.impl.PssDto;
import com.prodaja.entity.impl.Pss;
import com.prodaja.mapper.impl.PssMapper;
import com.prodaja.repository.impl.ProdavacRepository;
import com.prodaja.repository.impl.PssRepository;
import com.prodaja.repository.impl.StrucnaSpremaRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class PssServis {

    private final PssRepository repository;
    private final PssMapper mapper;
    private final ProdavacRepository prodavacRepository;
    private final StrucnaSpremaRepository strucnaSpremaRepository;

    public PssServis(PssRepository repository, PssMapper mapper,
                     ProdavacRepository prodavacRepository,
                     StrucnaSpremaRepository strucnaSpremaRepository) {
        this.repository = repository;
        this.mapper = mapper;
        this.prodavacRepository = prodavacRepository;
        this.strucnaSpremaRepository = strucnaSpremaRepository;
    }

    public List<PssDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public PssDto findById(Long id) throws Exception {
        return mapper.toDto(repository.findById(id));
    }

    public PssDto create(PssDto dto) throws Exception {
        Pss p = mapper.toEntity(dto);
        p.setId(null);
        povezi(p, dto);
        repository.save(p);
        return mapper.toDto(p);
    }

    public PssDto update(PssDto dto) throws Exception {
        Pss p = mapper.toEntity(dto);
        povezi(p, dto);
        repository.save(p);
        return mapper.toDto(p);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    private void povezi(Pss p, PssDto dto) throws Exception {
        if (dto.getProdavacId() != null) {
            p.setProdavac(prodavacRepository.findById(dto.getProdavacId()));
        }
        if (dto.getStrucnaSpremaId() != null) {
            p.setStrucnaSprema(strucnaSpremaRepository.findById(dto.getStrucnaSpremaId()));
        }
    }
}
