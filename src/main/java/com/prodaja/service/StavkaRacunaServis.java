package com.prodaja.service;

import com.prodaja.dto.impl.StavkaRacunaDto;
import com.prodaja.entity.impl.StavkaRacuna;
import com.prodaja.mapper.impl.StavkaRacunaMapper;
import com.prodaja.repository.impl.PiceRepository;
import com.prodaja.repository.impl.RacunRepository;
import com.prodaja.repository.impl.StavkaRacunaRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

/**
 * Predstavlja servis koji omogucava rad sa stavkama racuna, moze da vrati sve
 * stavke, jednu po id-u, da doda novu, izmeni postojecu i obrise stavku.
 * Prilikom dodavanja i izmene povezuje stavku sa racunom i picem i racuna
 * prodajnu vrednost stavke.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
@Service
public class StavkaRacunaServis {

    private final StavkaRacunaRepository repository;
    private final StavkaRacunaMapper mapper;
    private final RacunRepository racunRepository;
    private final PiceRepository piceRepository;

    /**
     * Kreira servis sa prosledjenim repozitorijumima i mapperom.
     *
     * @param repository repozitorijum stavki racuna
     * @param mapper mapper koji konvertuje izmedju StavkaRacuna i StavkaRacunaDto
     * @param racunRepository repozitorijum racuna koji se koristi za povezivanje sa racunom
     * @param piceRepository repozitorijum pica koji se koristi za povezivanje sa picem
     */
    public StavkaRacunaServis(StavkaRacunaRepository repository, StavkaRacunaMapper mapper,
                              RacunRepository racunRepository, PiceRepository piceRepository) {
        this.repository = repository;
        this.mapper = mapper;
        this.racunRepository = racunRepository;
        this.piceRepository = piceRepository;
    }

    /**
     * Vraca sve stavke racuna iz baze.
     *
     * @return Lista sa svim stavkama kao StavkaRacunaDto objekti ili prazna lista
     * ako u bazi nema nijedne stavke.
     */
    public List<StavkaRacunaDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    /**
     * Vraca stavku racuna iz baze na osnovu prosledjenog id-a.
     *
     * @param id id stavke koja se trazi.
     *
     * @return StavkaRacunaDto objekat sa podacima o pronadjenoj stavci.
     *
     * @throws java.lang.Exception ako stavka sa prosledjenim id-em ne postoji u bazi.
     */
    public StavkaRacunaDto findById(Long id) throws Exception {
        return mapper.toDto(repository.findById(id));
    }

    /**
     * Dodaje novu stavku racuna u bazu, povezuje je sa racunom i picem i racuna
     * prodajnu vrednost stavke.
     *
     * Id se ignorise i postavlja na null kako bi baza sama generisala novi.
     *
     * @param dto StavkaRacunaDto objekat sa podacima o stavci koja se dodaje.
     *
     * @return StavkaRacunaDto objekat sa podacima o sacuvanoj stavci ukljucujuci generisani id.
     *
     * @throws java.lang.Exception ako je zadat id racuna, a racun sa tim id-em ne postoji u
     * bazi, ili ako je zadat id pica, a pice sa tim id-em ne postoji u bazi.
     */
    public StavkaRacunaDto create(StavkaRacunaDto dto) throws Exception {
        StavkaRacuna s = mapper.toEntity(dto);
        s.setId(null);
        povezi(s, dto);
        repository.save(s);
        return mapper.toDto(s);
    }

    /**
     * Azurira postojecu stavku racuna u bazi, povezuje je sa racunom i picem i
     * racuna prodajnu vrednost stavke.
     *
     * @param dto StavkaRacunaDto objekat sa podacima o stavci koja se azurira.
     *
     * @return StavkaRacunaDto objekat sa podacima o azuriranoj stavci.
     *
     * @throws java.lang.Exception ako je zadat id racuna, a racun sa tim id-em ne postoji u
     * bazi, ili ako je zadat id pica, a pice sa tim id-em ne postoji u bazi.
     */
    public StavkaRacunaDto update(StavkaRacunaDto dto) throws Exception {
        StavkaRacuna s = mapper.toEntity(dto);
        povezi(s, dto);
        repository.save(s);
        return mapper.toDto(s);
    }

    /**
     * Brise stavku racuna iz baze na osnovu prosledjenog id-a.
     *
     * Ako stavka sa prosledjenim id-em ne postoji, metoda ne radi nista.
     *
     * @param id id stavke koja se brise.
     */
    public void delete(Long id) {
        repository.deleteById(id);
    }

    /**
     * Povezuje stavku sa racunom i picem na osnovu id-eva iz dto-a i racuna
     * prodajnu vrednost stavke kao proizvod prodajne cene i kolicine.
     *
     * Ako je id racuna null veza sa racunom se ne uspostavlja, a ako je id pica
     * null veza sa picem se ne uspostavlja. Prodajna vrednost se racuna samo ako
     * su i prodajna cena i kolicina zadate.
     *
     * @param s stavka koja se povezuje.
     * @param dto StavkaRacunaDto objekat iz koga se citaju id racuna i id pica.
     *
     * @throws java.lang.Exception ako je zadat id racuna, a racun sa tim id-em ne postoji u
     * bazi, ili ako je zadat id pica, a pice sa tim id-em ne postoji u bazi.
     */
    private void povezi(StavkaRacuna s, StavkaRacunaDto dto) throws Exception {
        if (dto.getRacunId() != null) {
            s.setRacun(racunRepository.findById(dto.getRacunId()));
        }
        if (dto.getPiceId() != null) {
            s.setPice(piceRepository.findById(dto.getPiceId()));
        }
        if (s.getProdajnaCena() != null && s.getKolicina() != null) {
            s.setProdajnaVrednost(s.getProdajnaCena() * s.getKolicina());
        }
    }
}
