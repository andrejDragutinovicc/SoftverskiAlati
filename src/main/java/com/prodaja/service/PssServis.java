package com.prodaja.service;

import com.prodaja.dto.impl.PssDto;
import com.prodaja.entity.impl.Pss;
import com.prodaja.mapper.impl.PssMapper;
import com.prodaja.repository.impl.ProdavacRepository;
import com.prodaja.repository.impl.PssRepository;
import com.prodaja.repository.impl.StrucnaSpremaRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

/**
 * Predstavlja servis koji omogucava rad sa vezama izmedju prodavca i strucne
 * spreme (Pss). Moze da vrati sve veze, jednu po id-u, da doda novu, izmeni
 * postojecu i obrise vezu. Prilikom dodavanja i izmene povezuje zapis sa
 * prodavcem i strucnom spremom.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
@Service
public class PssServis {

    private final PssRepository repository;
    private final PssMapper mapper;
    private final ProdavacRepository prodavacRepository;
    private final StrucnaSpremaRepository strucnaSpremaRepository;

    /**
     * Kreira servis sa prosledjenim repozitorijumima i mapperom.
     *
     * @param repository repozitorijum Pss zapisa
     * @param mapper mapper koji konvertuje izmedju Pss i PssDto
     * @param prodavacRepository repozitorijum prodavaca koji se koristi za povezivanje sa prodavcem
     * @param strucnaSpremaRepository repozitorijum strucnih sprema koji se koristi za povezivanje
     * sa strucnom spremom
     */
    public PssServis(PssRepository repository, PssMapper mapper,
                     ProdavacRepository prodavacRepository,
                     StrucnaSpremaRepository strucnaSpremaRepository) {
        this.repository = repository;
        this.mapper = mapper;
        this.prodavacRepository = prodavacRepository;
        this.strucnaSpremaRepository = strucnaSpremaRepository;
    }

    /**
     * Vraca sve Pss zapise iz baze.
     *
     * @return Lista sa svim Pss zapisima kao PssDto objekti ili prazna lista
     * ako u bazi nema nijednog zapisa.
     */
    public List<PssDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    /**
     * Vraca Pss zapis iz baze na osnovu prosledjenog id-a.
     *
     * @param id id Pss zapisa koji se trazi.
     *
     * @return PssDto objekat sa podacima o pronadjenom zapisu.
     *
     * @throws java.lang.Exception ako Pss zapis sa prosledjenim id-em ne postoji u bazi.
     */
    public PssDto findById(Long id) throws Exception {
        return mapper.toDto(repository.findById(id));
    }

    /**
     * Dodaje novi Pss zapis u bazu i povezuje ga sa prodavcem i strucnom spremom.
     *
     * Id se ignorise i postavlja na null kako bi baza sama generisala novi.
     *
     * @param dto PssDto objekat sa podacima o zapisu koji se dodaje.
     *
     * @return PssDto objekat sa podacima o sacuvanom zapisu ukljucujuci generisani id.
     *
     * @throws java.lang.Exception ako je zadat id prodavca, a prodavac sa tim id-em ne
     * postoji u bazi, ili ako je zadat id strucne spreme, a strucna sprema sa tim id-em
     * ne postoji u bazi.
     */
    public PssDto create(PssDto dto) throws Exception {
        Pss p = mapper.toEntity(dto);
        p.setId(null);
        povezi(p, dto);
        repository.save(p);
        return mapper.toDto(p);
    }

    /**
     * Azurira postojeci Pss zapis u bazi i povezuje ga sa prodavcem i strucnom spremom.
     *
     * @param dto PssDto objekat sa podacima o zapisu koji se azurira.
     *
     * @return PssDto objekat sa podacima o azuriranom zapisu.
     *
     * @throws java.lang.Exception ako je zadat id prodavca, a prodavac sa tim id-em ne
     * postoji u bazi, ili ako je zadat id strucne spreme, a strucna sprema sa tim id-em
     * ne postoji u bazi.
     */
    public PssDto update(PssDto dto) throws Exception {
        Pss p = mapper.toEntity(dto);
        povezi(p, dto);
        repository.save(p);
        return mapper.toDto(p);
    }

    /**
     * Brise Pss zapis iz baze na osnovu prosledjenog id-a.
     *
     * Ako zapis sa prosledjenim id-em ne postoji, metoda ne radi nista.
     *
     * @param id id Pss zapisa koji se brise.
     */
    public void delete(Long id) {
        repository.deleteById(id);
    }

    /**
     * Povezuje Pss zapis sa prodavcem i strucnom spremom na osnovu id-eva iz dto-a.
     *
     * Ako je id prodavca null veza sa prodavcem se ne uspostavlja, a ako je id
     * strucne spreme null veza sa strucnom spremom se ne uspostavlja.
     *
     * @param p Pss zapis koji se povezuje.
     * @param dto PssDto objekat iz koga se citaju id prodavca i id strucne spreme.
     *
     * @throws java.lang.Exception ako je zadat id prodavca, a prodavac sa tim id-em ne
     * postoji u bazi, ili ako je zadat id strucne spreme, a strucna sprema sa tim id-em
     * ne postoji u bazi.
     */
    private void povezi(Pss p, PssDto dto) throws Exception {
        if (dto.getProdavacId() != null) {
            p.setProdavac(prodavacRepository.findById(dto.getProdavacId()));
        }
        if (dto.getStrucnaSpremaId() != null) {
            p.setStrucnaSprema(strucnaSpremaRepository.findById(dto.getStrucnaSpremaId()));
        }
    }
}
