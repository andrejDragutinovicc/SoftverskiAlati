package com.prodaja.service;

import com.prodaja.dto.impl.PravnoLiceDto;
import com.prodaja.entity.impl.PravnoLice;
import com.prodaja.mapper.impl.PravnoLiceMapper;
import com.prodaja.repository.impl.GradRepository;
import com.prodaja.repository.impl.PravnoLiceRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

/**
 * Predstavlja servis koji omogucava rad sa pravnim licima, moze da vrati
 * sva pravna lica, jedno po id-u, da doda novo, izmeni postojece i obrise
 * pravno lice. Prilikom dodavanja i izmene povezuje pravno lice sa gradom.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
@Service
public class PravnoLiceServis {

    private final PravnoLiceRepository repository;
    private final PravnoLiceMapper mapper;
    private final GradRepository gradRepository;

    /**
     * Kreira servis sa prosledjenim repozitorijumima i mapperom.
     *
     * @param repository repozitorijum pravnih lica
     * @param mapper mapper koji konvertuje izmedju PravnoLice i PravnoLiceDto
     * @param gradRepository repozitorijum gradova koji se koristi za povezivanje sa gradom
     */
    public PravnoLiceServis(PravnoLiceRepository repository, PravnoLiceMapper mapper,
                            GradRepository gradRepository) {
        this.repository = repository;
        this.mapper = mapper;
        this.gradRepository = gradRepository;
    }

    /**
     * Vraca sva pravna lica iz baze.
     *
     * @return Lista sa svim pravnim licima kao PravnoLiceDto objekti ili prazna
     * lista ako u bazi nema nijednog pravnog lica.
     */
    public List<PravnoLiceDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    /**
     * Vraca pravno lice iz baze na osnovu prosledjenog id-a.
     *
     * @param id id pravnog lica koje se trazi.
     *
     * @return PravnoLiceDto objekat sa podacima o pronadjenom pravnom licu.
     *
     * @throws java.lang.Exception ako pravno lice sa prosledjenim id-em ne postoji u bazi.
     */
    public PravnoLiceDto findById(Long id) throws Exception {
        return mapper.toDto(repository.findById(id));
    }

    /**
     * Dodaje novo pravno lice u bazu i povezuje ga sa gradom.
     *
     * Id se ignorise i postavlja na null kako bi baza sama generisala novi.
     * Ako je u dto-u zadat id grada, pravno lice se povezuje sa tim gradom.
     *
     * @param dto PravnoLiceDto objekat sa podacima o pravnom licu koje se dodaje.
     *
     * @return PravnoLiceDto objekat sa podacima o sacuvanom pravnom licu
     * ukljucujuci generisani id.
     *
     * @throws java.lang.Exception ako je zadat id grada, a grad sa tim id-em ne postoji u bazi.
     */
    public PravnoLiceDto create(PravnoLiceDto dto) throws Exception {
        PravnoLice pl = mapper.toEntity(dto);
        pl.setId(null);
        povezGrad(pl, dto.getGradId());
        repository.save(pl);
        return mapper.toDto(pl);
    }

    /**
     * Azurira postojece pravno lice u bazi i povezuje ga sa gradom.
     *
     * Ako je u dto-u zadat id grada, pravno lice se povezuje sa tim gradom.
     *
     * @param dto PravnoLiceDto objekat sa podacima o pravnom licu koje se azurira.
     *
     * @return PravnoLiceDto objekat sa podacima o azuriranom pravnom licu.
     *
     * @throws java.lang.Exception ako je zadat id grada, a grad sa tim id-em ne postoji u bazi.
     */
    public PravnoLiceDto update(PravnoLiceDto dto) throws Exception {
        PravnoLice pl = mapper.toEntity(dto);
        povezGrad(pl, dto.getGradId());
        repository.save(pl);
        return mapper.toDto(pl);
    }

    /**
     * Brise pravno lice iz baze na osnovu prosledjenog id-a.
     *
     * Ako pravno lice sa prosledjenim id-em ne postoji, metoda ne radi nista.
     *
     * @param id id pravnog lica koje se brise.
     */
    public void delete(Long id) {
        repository.deleteById(id);
    }

    /**
     * Povezuje pravno lice sa gradom na osnovu prosledjenog id-a grada.
     *
     * Ako je id grada null, veza se ne uspostavlja.
     *
     * @param pl pravno lice koje se povezuje sa gradom.
     * @param gradId id grada sa kojim se pravno lice povezuje.
     *
     * @throws java.lang.Exception ako je zadat id grada, a grad sa tim id-em ne postoji u bazi.
     */
    private void povezGrad(PravnoLice pl, Long gradId) throws Exception {
        if (gradId != null) {
            pl.setGrad(gradRepository.findById(gradId));
        }
    }
}
