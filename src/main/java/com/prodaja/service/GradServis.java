package com.prodaja.service;

import com.prodaja.dto.impl.GradDto;
import com.prodaja.entity.impl.Grad;
import com.prodaja.mapper.impl.GradMapper;
import com.prodaja.repository.impl.GradRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

/**
 * Predstavlja servis koji omogucava rad sa gradovima, moze da vrati
 * sve gradove, jedan grad po id-u, da doda novi, izmeni postojeci i obrise grad.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
@Service
public class GradServis {

    private final GradRepository repository;
    private final GradMapper mapper;

    /**
     * Kreira servis sa prosledjenim repozitorijumom i mapperom.
     *
     * @param repository repozitorijum gradova
     * @param mapper mapper koji konvertuje izmedju Grad i GradDto
     */
    public GradServis(GradRepository repository, GradMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    /**
     * Vraca sve gradove iz baze.
     *
     * @return Lista sa svim gradovima kao GradDto objekti ili prazna lista
     * ako u bazi nema nijednog grada.
     */
    public List<GradDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    /**
     * Vraca grad iz baze na osnovu prosledjenog id-a.
     *
     * @param id id grada koji se trazi.
     *
     * @return GradDto objekat sa podacima o pronadjenom gradu.
     *
     * @throws java.lang.Exception ako grad sa prosledjenim id-em ne postoji u bazi.
     */
    public GradDto findById(Long id) throws Exception {
        return mapper.toDto(repository.findById(id));
    }

    /**
     * Dodaje novi grad u bazu.
     *
     * Id se ignorise i postavlja na null kako bi baza sama generisala novi.
     *
     * @param dto GradDto objekat sa podacima o gradu koji se dodaje.
     *
     * @return GradDto objekat sa podacima o sacuvanom gradu ukljucujuci generisani id.
     */
    public GradDto create(GradDto dto) {
        Grad grad = mapper.toEntity(dto);
        grad.setId(null);
        repository.save(grad);
        return mapper.toDto(grad);
    }

    /**
     * Azurira postojeci grad u bazi.
     *
     * @param dto GradDto objekat sa podacima o gradu koji se azurira.
     *
     * @return GradDto objekat sa podacima o azuriranom gradu.
     */
    public GradDto update(GradDto dto) {
        Grad grad = mapper.toEntity(dto);
        repository.save(grad);
        return mapper.toDto(grad);
    }

    /**
     * Brise grad iz baze na osnovu prosledjenog id-a.
     *
     * Ako grad sa prosledjenim id-em ne postoji, metoda ne radi nista.
     *
     * @param id id grada koji se brise.
     */
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
