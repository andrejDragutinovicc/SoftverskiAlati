package com.prodaja.service;

import com.prodaja.dto.impl.KupacDto;
import com.prodaja.mapper.impl.KupacMapper;
import com.prodaja.repository.impl.KupacRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

/**
 * Predstavlja servis koji omogucava rad sa kupcima bez obzira na to da li su
 * fizicka ili pravna lica. Moze da vrati sve kupce, jednog kupca po id-u i da
 * obrise kupca.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
@Service
public class KupacServis {

    private final KupacRepository repository;
    private final KupacMapper mapper;

    /**
     * Kreira servis sa prosledjenim repozitorijumom i mapperom.
     *
     * @param repository repozitorijum kupaca
     * @param mapper mapper koji konvertuje izmedju Kupac i KupacDto
     */
    public KupacServis(KupacRepository repository, KupacMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    /**
     * Vraca sve kupce iz baze.
     *
     * @return Lista sa svim kupcima kao KupacDto objekti ili prazna lista
     * ako u bazi nema nijednog kupca.
     */
    public List<KupacDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    /**
     * Vraca kupca iz baze na osnovu prosledjenog id-a.
     *
     * @param id id kupca koji se trazi.
     *
     * @return KupacDto objekat sa podacima o pronadjenom kupcu.
     *
     * @throws java.lang.Exception ako kupac sa prosledjenim id-em ne postoji u bazi.
     */
    public KupacDto findById(Long id) throws Exception {
        return mapper.toDto(repository.findById(id));
    }

    /**
     * Brise kupca iz baze na osnovu prosledjenog id-a.
     *
     * Ako kupac sa prosledjenim id-em ne postoji, metoda ne radi nista.
     *
     * @param id, id kupca koji se brise.
     */
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
