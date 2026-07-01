package com.prodaja.service;

import com.prodaja.dto.impl.RacunDto;
import com.prodaja.entity.impl.Racun;
import com.prodaja.mapper.impl.RacunMapper;
import com.prodaja.repository.impl.KupacRepository;
import com.prodaja.repository.impl.ProdavacRepository;
import com.prodaja.repository.impl.RacunRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

/**
 * Predstavlja servis koji omogucava rad sa racunima, moze da vrati sve racune,
 * jedan po id-u, da doda novi, izmeni postojeci i obrise racun. Prilikom
 * dodavanja i izmene povezuje racun sa prodavcem i kupcem.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
@Service
public class RacunServis {

    private final RacunRepository repository;
    private final RacunMapper mapper;
    private final ProdavacRepository prodavacRepository;
    private final KupacRepository kupacRepository;

    /**
     * Kreira servis sa prosledjenim repozitorijumima i mapperom.
     *
     * @param repository repozitorijum racuna
     * @param mapper mapper koji konvertuje izmedju Racun i RacunDto
     * @param prodavacRepository repozitorijum prodavaca koji se koristi za povezivanje sa prodavcem
     * @param kupacRepository repozitorijum kupaca koji se koristi za povezivanje sa kupcem
     */
    public RacunServis(RacunRepository repository, RacunMapper mapper,
                       ProdavacRepository prodavacRepository, KupacRepository kupacRepository) {
        this.repository = repository;
        this.mapper = mapper;
        this.prodavacRepository = prodavacRepository;
        this.kupacRepository = kupacRepository;
    }

    /**
     * Vraca sve racune iz baze.
     *
     * @return Lista sa svim racunima kao RacunDto objekti ili prazna lista
     * ako u bazi nema nijednog racuna.
     */
    public List<RacunDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    /**
     * Vraca racun iz baze na osnovu prosledjenog id-a.
     *
     * @param id id racuna koji se trazi.
     *
     * @return RacunDto objekat sa podacima o pronadjenom racunu.
     *
     * @throws java.lang.Exception ako racun sa prosledjenim id-em ne postoji u bazi.
     */
    public RacunDto findById(Long id) throws Exception {
        return mapper.toDto(repository.findById(id));
    }

    /**
     * Dodaje novi racun u bazu i povezuje ga sa prodavcem i kupcem.
     *
     * Id se ignorise i postavlja na null kako bi baza sama generisala novi.
     *
     * @param dto RacunDto objekat sa podacima o racunu koji se dodaje.
     *
     * @return RacunDto objekat sa podacima o sacuvanom racunu ukljucujuci generisani id.
     *
     * @throws java.lang.Exception ako je zadat id prodavca, a prodavac sa tim id-em ne
     * postoji u bazi, ili ako je zadat id kupca, a kupac sa tim id-em ne postoji u bazi.
     */
    public RacunDto create(RacunDto dto) throws Exception {
        Racun r = mapper.toEntity(dto);
        r.setId(null);
        povezi(r, dto);
        repository.save(r);
        return mapper.toDto(r);
    }

    /**
     * Azurira postojeci racun u bazi i povezuje ga sa prodavcem i kupcem.
     *
     * @param dto RacunDto objekat sa podacima o racunu koji se azurira.
     *
     * @return RacunDto objekat sa podacima o azuriranom racunu.
     *
     * @throws java.lang.Exception ako je zadat id prodavca, a prodavac sa tim id-em ne
     * postoji u bazi, ili ako je zadat id kupca, a kupac sa tim id-em ne postoji u bazi.
     */
    public RacunDto update(RacunDto dto) throws Exception {
        Racun r = mapper.toEntity(dto);
        povezi(r, dto);
        repository.save(r);
        return mapper.toDto(r);
    }

    /**
     * Brise racun iz baze na osnovu prosledjenog id-a.
     *
     * Ako racun sa prosledjenim id-em ne postoji, metoda ne radi nista.
     *
     * @param id id racuna koji se brise.
     */
    public void delete(Long id) {
        repository.deleteById(id);
    }

    /**
     * Povezuje racun sa prodavcem i kupcem na osnovu id-eva iz dto-a.
     *
     * Ako je id prodavca null veza sa prodavcem se ne uspostavlja, a ako je id
     * kupca null veza sa kupcem se ne uspostavlja.
     *
     * @param r racun koji se povezuje.
     * @param dto RacunDto objekat iz koga se citaju id prodavca i id kupca.
     *
     * @throws java.lang.Exception ako je zadat id prodavca, a prodavac sa tim id-em ne
     * postoji u bazi, ili ako je zadat id kupca, a kupac sa tim id-em ne postoji u bazi.
     */
    private void povezi(Racun r, RacunDto dto) throws Exception {
        if (dto.getProdavacId() != null) {
            r.setProdavac(prodavacRepository.findById(dto.getProdavacId()));
        }
        if (dto.getKupacId() != null) {
            r.setKupac(kupacRepository.findById(dto.getKupacId()));
        }
    }
}
