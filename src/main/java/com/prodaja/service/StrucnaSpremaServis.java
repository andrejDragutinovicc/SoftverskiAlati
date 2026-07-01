package com.prodaja.service;

import com.prodaja.dto.impl.StrucnaSpremaDto;
import com.prodaja.entity.impl.StrucnaSprema;
import com.prodaja.mapper.impl.StrucnaSpremaMapper;
import com.prodaja.repository.impl.StrucnaSpremaRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

/**
 * Predstavlja servis koji omogucava rad sa strucnim spremama, moze da vrati
 * sve strucne spreme, jednu po id-u, da doda novu, izmeni postojecu i obrise
 * strucnu spremu.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
@Service
public class StrucnaSpremaServis {

    private final StrucnaSpremaRepository repository;
    private final StrucnaSpremaMapper mapper;

    /**
     * Kreira servis sa prosledjenim repozitorijumom i mapperom.
     *
     * @param repository repozitorijum strucnih sprema
     * @param mapper mapper koji konvertuje izmedju StrucnaSprema i StrucnaSpremaDto
     */
    public StrucnaSpremaServis(StrucnaSpremaRepository repository, StrucnaSpremaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    /**
     * Vraca sve strucne spreme iz baze.
     *
     * @return Lista sa svim strucnim spremama kao StrucnaSpremaDto objekti ili prazna
     * lista ako u bazi nema nijedne strucne spreme.
     */
    public List<StrucnaSpremaDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    /**
     * Vraca strucnu spremu iz baze na osnovu prosledjenog id-a.
     *
     * @param id id strucne spreme koja se trazi.
     *
     * @return StrucnaSpremaDto objekat sa podacima o pronadjenoj strucnoj spremi.
     *
     * @throws java.lang.Exception ako strucna sprema sa prosledjenim id-em ne postoji u bazi.
     */
    public StrucnaSpremaDto findById(Long id) throws Exception {
        return mapper.toDto(repository.findById(id));
    }

    /**
     * Dodaje novu strucnu spremu u bazu.
     *
     * Id se ignorise i postavlja na null kako bi baza sama generisala novi.
     *
     * @param dto StrucnaSpremaDto objekat sa podacima o strucnoj spremi koja se dodaje.
     *
     * @return StrucnaSpremaDto objekat sa podacima o sacuvanoj strucnoj spremi
     * ukljucujuci generisani id.
     */
    public StrucnaSpremaDto create(StrucnaSpremaDto dto) {
        StrucnaSprema ss = mapper.toEntity(dto);
        ss.setId(null);
        repository.save(ss);
        return mapper.toDto(ss);
    }

    /**
     * Azurira postojecu strucnu spremu u bazi.
     *
     * @param dto StrucnaSpremaDto objekat sa podacima o strucnoj spremi koja se azurira.
     *
     * @return StrucnaSpremaDto objekat sa podacima o azuriranoj strucnoj spremi.
     */
    public StrucnaSpremaDto update(StrucnaSpremaDto dto) {
        StrucnaSprema ss = mapper.toEntity(dto);
        repository.save(ss);
        return mapper.toDto(ss);
    }

    /**
     * Brise strucnu spremu iz baze na osnovu prosledjenog id-a.
     *
     * Ako strucna sprema sa prosledjenim id-em ne postoji, metoda ne radi nista.
     *
     * @param id id strucne spreme koja se brise.
     */
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
