package com.prodaja.service;

import com.prodaja.dto.impl.PiceDto;
import com.prodaja.entity.impl.Pice;
import com.prodaja.mapper.impl.PiceMapper;
import com.prodaja.repository.impl.PiceRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class PiceServis {

    private final PiceRepository repository;
    private final PiceMapper mapper;

    public PiceServis(PiceRepository repository, PiceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<PiceDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public PiceDto findById(Long id) throws Exception {
        return mapper.toDto(repository.findById(id));
    }

    public PiceDto create(PiceDto dto) {
        Pice pice = mapper.toEntity(dto);
        pice.setId(null);
        repository.save(pice);
        return mapper.toDto(pice);
    }

    public PiceDto update(PiceDto dto) {
        Pice pice = mapper.toEntity(dto);
        repository.save(pice);
        return mapper.toDto(pice);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
