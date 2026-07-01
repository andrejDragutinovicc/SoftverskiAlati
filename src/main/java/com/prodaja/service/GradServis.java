package com.prodaja.service;

import com.prodaja.dto.impl.GradDto;
import com.prodaja.entity.impl.Grad;
import com.prodaja.mapper.impl.GradMapper;
import com.prodaja.repository.impl.GradRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class GradServis {

    private final GradRepository repository;
    private final GradMapper mapper;

    public GradServis(GradRepository repository, GradMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<GradDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public GradDto findById(Long id) throws Exception {
        return mapper.toDto(repository.findById(id));
    }

    public GradDto create(GradDto dto) {
        Grad grad = mapper.toEntity(dto);
        grad.setId(null);
        repository.save(grad);
        return mapper.toDto(grad);
    }

    public GradDto update(GradDto dto) {
        Grad grad = mapper.toEntity(dto);
        repository.save(grad);
        return mapper.toDto(grad);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
