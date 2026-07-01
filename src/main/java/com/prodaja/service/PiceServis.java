package com.prodaja.service;

import com.prodaja.dto.impl.PiceDto;
import com.prodaja.entity.impl.Pice;
import com.prodaja.mapper.impl.PiceMapper;
import com.prodaja.repository.impl.PiceRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

/**
 * Predstavlja servis koji omogucava rad sa picima, moze da vrati
 * sva pica, jedno pice po id-u, da doda novo, izmeni postojece i obrise pice.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
@Service
public class PiceServis {

    private final PiceRepository repository;
    private final PiceMapper mapper;

    /**
     * Kreira servis sa prosledjenim repozitorijumom i mapperom.
     *
     * @param repository repozitorijum pica
     * @param mapper mapper koji konvertuje izmedju Pice i PiceDto
     */
    public PiceServis(PiceRepository repository, PiceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    /**
     * Vraca sva pica iz baze.
     *
     * @return Lista sa svim picima kao PiceDto objekti ili prazna lista
     * ako u bazi nema nijednog pica.
     */
    public List<PiceDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    /**
     * Vraca pice iz baze na osnovu prosledjenog id-a.
     *
     * @param id id pica koje se trazi.
     *
     * @return PiceDto objekat sa podacima o pronadjenom picu.
     *
     * @throws java.lang.Exception ako pice sa prosledjenim id-em ne postoji u bazi.
     */
    public PiceDto findById(Long id) throws Exception {
        return mapper.toDto(repository.findById(id));
    }

    /**
     * Dodaje novo pice u bazu.
     *
     * Id se ignorise i postavlja na null kako bi baza sama generisala novi.
     *
     * @param dto PiceDto objekat sa podacima o picu koje se dodaje.
     *
     * @return PiceDto objekat sa podacima o sacuvanom picu ukljucujuci generisani id.
     */
    public PiceDto create(PiceDto dto) {
        Pice pice = mapper.toEntity(dto);
        pice.setId(null);
        repository.save(pice);
        return mapper.toDto(pice);
    }

    /**
     * Azurira postojece pice u bazi.
     *
     * @param dto PiceDto objekat sa podacima o picu koje se azurira.
     *
     * @return PiceDto objekat sa podacima o azuriranom picu.
     */
    public PiceDto update(PiceDto dto) {
        Pice pice = mapper.toEntity(dto);
        repository.save(pice);
        return mapper.toDto(pice);
    }

    /**
     * Brise pice iz baze na osnovu prosledjenog id-a.
     *
     * Ako pice sa prosledjenim id-em ne postoji, metoda ne radi nista.
     *
     * @param id id pica koje se brise.
     */
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
