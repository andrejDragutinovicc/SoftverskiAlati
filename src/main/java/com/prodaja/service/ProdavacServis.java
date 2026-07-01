package com.prodaja.service;

import com.prodaja.dto.impl.ProdavacDto;
import com.prodaja.entity.impl.Prodavac;
import com.prodaja.mapper.impl.ProdavacMapper;
import com.prodaja.repository.impl.ProdavacRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

/**
 * Predstavlja servis koji omogucava rad sa prodavcima, moze da vrati
 * sve prodavce, jednog prodavca po id-u, da doda novog, izmeni postojeceg
 * i obrise prodavca.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
@Service
public class ProdavacServis {

    private final ProdavacRepository repository;
    private final ProdavacMapper mapper;

    /**
     * Kreira servis sa prosledjenim repozitorijumom i mapperom.
     *
     * @param repository repozitorijum prodavaca
     * @param mapper mapper koji konvertuje izmedju Prodavac i ProdavacDto
     */
    public ProdavacServis(ProdavacRepository repository, ProdavacMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    /**
     * Vraca sve prodavce iz baze.
     *
     * @return Lista sa svim prodavcima kao ProdavacDto objekti ili prazna lista
     * ako u bazi nema nijednog prodavca.
     */
    public List<ProdavacDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    /**
     * Vraca prodavca iz baze na osnovu prosledjenog id-a.
     *
     * @param id id prodavca koji se trazi.
     *
     * @return ProdavacDto objekat sa podacima o pronadjenom prodavcu.
     *
     * @throws java.lang.Exception ako prodavac sa prosledjenim id-em ne postoji u bazi.
     */
    public ProdavacDto findById(Long id) throws Exception {
        return mapper.toDto(repository.findById(id));
    }

    /**
     * Dodaje novog prodavca u bazu.
     *
     * Id se ignorise i postavlja na null kako bi baza sama generisala novi.
     *
     * @param dto ProdavacDto objekat sa podacima o prodavcu koji se dodaje.
     *
     * @return ProdavacDto objekat sa podacima o sacuvanom prodavcu ukljucujuci generisani id.
     */
    public ProdavacDto create(ProdavacDto dto) {
        Prodavac p = mapper.toEntity(dto);
        p.setId(null);
        repository.save(p);
        return mapper.toDto(p);
    }

    /**
     * Azurira postojeceg prodavca u bazi.
     *
     * @param dto ProdavacDto objekat sa podacima o prodavcu koji se azurira.
     *
     * @return ProdavacDto objekat sa podacima o azuriranom prodavcu.
     */
    public ProdavacDto update(ProdavacDto dto) {
        Prodavac p = mapper.toEntity(dto);
        repository.save(p);
        return mapper.toDto(p);
    }

    /**
     * Brise prodavca iz baze na osnovu prosledjenog id-a.
     *
     * Ako prodavac sa prosledjenim id-em ne postoji, metoda ne radi nista.
     *
     * @param id id prodavca koji se brise.
     */
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
