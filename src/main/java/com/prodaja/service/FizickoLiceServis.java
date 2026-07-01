package com.prodaja.service;

import com.prodaja.dto.impl.FizickoLiceDto;
import com.prodaja.entity.impl.FizickoLice;
import com.prodaja.mapper.impl.FizickoLiceMapper;
import com.prodaja.repository.impl.FizickoLiceRepository;
import com.prodaja.repository.impl.GradRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class FizickoLiceServis {

    private final FizickoLiceRepository repository;
    private final FizickoLiceMapper mapper;
    private final GradRepository gradRepository;

    public FizickoLiceServis(FizickoLiceRepository repository, FizickoLiceMapper mapper,
                             GradRepository gradRepository) {
        this.repository = repository;
        this.mapper = mapper;
        this.gradRepository = gradRepository;
    }

    public List<FizickoLiceDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public FizickoLiceDto findById(Long id) throws Exception {
        return mapper.toDto(repository.findById(id));
    }

    public FizickoLiceDto create(FizickoLiceDto dto) throws Exception {
        FizickoLice fl = mapper.toEntity(dto);
        fl.setId(null);
        povezGrad(fl, dto.getGradId());
        repository.save(fl);
        return mapper.toDto(fl);
    }

    public FizickoLiceDto update(FizickoLiceDto dto) throws Exception {
        FizickoLice fl = mapper.toEntity(dto);
        povezGrad(fl, dto.getGradId());
        repository.save(fl);
        return mapper.toDto(fl);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    private void povezGrad(FizickoLice fl, Long gradId) throws Exception {
        if (gradId != null) {
            fl.setGrad(gradRepository.findById(gradId));
        }
    }
}
