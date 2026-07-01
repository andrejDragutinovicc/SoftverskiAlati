package com.prodaja.service;

import com.prodaja.dto.impl.ProdavacDto;
import com.prodaja.entity.impl.Prodavac;
import com.prodaja.mapper.impl.ProdavacMapper;
import com.prodaja.repository.impl.ProdavacRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class ProdavacServis {

    private final ProdavacRepository repository;
    private final ProdavacMapper mapper;

    public ProdavacServis(ProdavacRepository repository, ProdavacMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<ProdavacDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public ProdavacDto findById(Long id) throws Exception {
        return mapper.toDto(repository.findById(id));
    }

    public ProdavacDto create(ProdavacDto dto) {
        Prodavac p = mapper.toEntity(dto);
        p.setId(null);
        repository.save(p);
        return mapper.toDto(p);
    }

    public ProdavacDto update(ProdavacDto dto) {
        Prodavac p = mapper.toEntity(dto);
        repository.save(p);
        return mapper.toDto(p);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
