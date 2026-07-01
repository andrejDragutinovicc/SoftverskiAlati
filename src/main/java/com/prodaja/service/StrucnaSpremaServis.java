package com.prodaja.service;

import com.prodaja.dto.impl.StrucnaSpremaDto;
import com.prodaja.entity.impl.StrucnaSprema;
import com.prodaja.mapper.impl.StrucnaSpremaMapper;
import com.prodaja.repository.impl.StrucnaSpremaRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class StrucnaSpremaServis {

    private final StrucnaSpremaRepository repository;
    private final StrucnaSpremaMapper mapper;

    public StrucnaSpremaServis(StrucnaSpremaRepository repository, StrucnaSpremaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<StrucnaSpremaDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public StrucnaSpremaDto findById(Long id) throws Exception {
        return mapper.toDto(repository.findById(id));
    }

    public StrucnaSpremaDto create(StrucnaSpremaDto dto) {
        StrucnaSprema ss = mapper.toEntity(dto);
        ss.setId(null);
        repository.save(ss);
        return mapper.toDto(ss);
    }

    public StrucnaSpremaDto update(StrucnaSpremaDto dto) {
        StrucnaSprema ss = mapper.toEntity(dto);
        repository.save(ss);
        return mapper.toDto(ss);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
