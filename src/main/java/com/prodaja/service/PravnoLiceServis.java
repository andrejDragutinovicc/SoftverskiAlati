package com.prodaja.service;

import com.prodaja.dto.impl.PravnoLiceDto;
import com.prodaja.entity.impl.PravnoLice;
import com.prodaja.mapper.impl.PravnoLiceMapper;
import com.prodaja.repository.impl.GradRepository;
import com.prodaja.repository.impl.PravnoLiceRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class PravnoLiceServis {

    private final PravnoLiceRepository repository;
    private final PravnoLiceMapper mapper;
    private final GradRepository gradRepository;

    public PravnoLiceServis(PravnoLiceRepository repository, PravnoLiceMapper mapper,
                            GradRepository gradRepository) {
        this.repository = repository;
        this.mapper = mapper;
        this.gradRepository = gradRepository;
    }

    public List<PravnoLiceDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public PravnoLiceDto findById(Long id) throws Exception {
        return mapper.toDto(repository.findById(id));
    }

    public PravnoLiceDto create(PravnoLiceDto dto) throws Exception {
        PravnoLice pl = mapper.toEntity(dto);
        pl.setId(null);
        povezGrad(pl, dto.getGradId());
        repository.save(pl);
        return mapper.toDto(pl);
    }

    public PravnoLiceDto update(PravnoLiceDto dto) throws Exception {
        PravnoLice pl = mapper.toEntity(dto);
        povezGrad(pl, dto.getGradId());
        repository.save(pl);
        return mapper.toDto(pl);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    private void povezGrad(PravnoLice pl, Long gradId) throws Exception {
        if (gradId != null) {
            pl.setGrad(gradRepository.findById(gradId));
        }
    }
}
