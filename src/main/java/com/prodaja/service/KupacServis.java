package com.prodaja.service;

import com.prodaja.dto.impl.KupacDto;
import com.prodaja.mapper.impl.KupacMapper;
import com.prodaja.repository.impl.KupacRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class KupacServis {

    private final KupacRepository repository;
    private final KupacMapper mapper;

    public KupacServis(KupacRepository repository, KupacMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<KupacDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public KupacDto findById(Long id) throws Exception {
        return mapper.toDto(repository.findById(id));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
