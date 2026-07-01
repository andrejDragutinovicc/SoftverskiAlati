package com.prodaja.service;

import com.prodaja.dto.impl.FizickoLiceDto;
import com.prodaja.entity.impl.FizickoLice;
import com.prodaja.mapper.impl.FizickoLiceMapper;
import com.prodaja.repository.impl.FizickoLiceRepository;
import com.prodaja.repository.impl.GradRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

/**
 * Predstavlja servis koji omogucava rad sa fizickim licima, moze da vrati
 * sva fizicka lica, jedno po id-u, da doda novo, izmeni postojece i obrise
 * fizicko lice. Prilikom dodavanja i izmene povezuje fizicko lice sa gradom.
 *
 * @author Andrej Dragutinovic
 * @version 1.0
 */
@Service
public class FizickoLiceServis {

    private final FizickoLiceRepository repository;
    private final FizickoLiceMapper mapper;
    private final GradRepository gradRepository;

    /**
     * Kreira servis sa prosledjenim repozitorijumima i mapperom.
     *
     * @param repository repozitorijum fizickih lica
     * @param mapper mapper koji konvertuje izmedju FizickoLice i FizickoLiceDto
     * @param gradRepository repozitorijum gradova koji se koristi za povezivanje sa gradom
     */
    public FizickoLiceServis(FizickoLiceRepository repository, FizickoLiceMapper mapper,
                             GradRepository gradRepository) {
        this.repository = repository;
        this.mapper = mapper;
        this.gradRepository = gradRepository;
    }

    /**
     * Vraca sva fizicka lica iz baze.
     *
     * @return Lista sa svim fizickim licima kao FizickoLiceDto objekti ili prazna
     * lista ako u bazi nema nijednog fizickog lica.
     */
    public List<FizickoLiceDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    /**
     * Vraca fizicko lice iz baze na osnovu prosledjenog id-a.
     *
     * @param id id fizickog lica koje se trazi.
     *
     * @return FizickoLiceDto objekat sa podacima o pronadjenom fizickom licu.
     *
     * @throws java.lang.Exception ako fizicko lice sa prosledjenim id-em ne postoji u bazi.
     */
    public FizickoLiceDto findById(Long id) throws Exception {
        return mapper.toDto(repository.findById(id));
    }

    /**
     * Dodaje novo fizicko lice u bazu i povezuje ga sa gradom.
     *
     * Id se ignorise i postavlja na null kako bi baza sama generisala novi.
     * Ako je u dto-u zadat id grada, fizicko lice se povezuje sa tim gradom.
     *
     * @param dto FizickoLiceDto objekat sa podacima o fizickom licu koje se dodaje.
     *
     * @return FizickoLiceDto objekat sa podacima o sacuvanom fizickom licu
     * ukljucujuci generisani id.
     *
     * @throws java.lang.Exception ako je zadat id grada, a grad sa tim id-em ne postoji u bazi.
     */
    public FizickoLiceDto create(FizickoLiceDto dto) throws Exception {
        FizickoLice fl = mapper.toEntity(dto);
        fl.setId(null);
        povezGrad(fl, dto.getGradId());
        repository.save(fl);
        return mapper.toDto(fl);
    }

    /**
     * Azurira postojece fizicko lice u bazi i povezuje ga sa gradom.
     *
     * Ako je u dto-u zadat id grada, fizicko lice se povezuje sa tim gradom.
     *
     * @param dto FizickoLiceDto objekat sa podacima o fizickom licu koje se azurira.
     *
     * @return FizickoLiceDto objekat sa podacima o azuriranom fizickom licu.
     *
     * @throws java.lang.Exception ako je zadat id grada, a grad sa tim id-em ne postoji u bazi.
     */
    public FizickoLiceDto update(FizickoLiceDto dto) throws Exception {
        FizickoLice fl = mapper.toEntity(dto);
        povezGrad(fl, dto.getGradId());
        repository.save(fl);
        return mapper.toDto(fl);
    }

    /**
     * Brise fizicko lice iz baze na osnovu prosledjenog id-a.
     *
     * Ako fizicko lice sa prosledjenim id-em ne postoji, metoda ne radi nista.
     *
     * @param id id fizickog lica koje se brise.
     */
    public void delete(Long id) {
        repository.deleteById(id);
    }

    /**
     * Povezuje fizicko lice sa gradom na osnovu prosledjenog id-a grada.
     *
     * Ako je id grada null, veza se ne uspostavlja.
     *
     * @param fl fizicko lice koje se povezuje sa gradom.
     * @param gradId id grada sa kojim se fizicko lice povezuje.
     *
     * @throws java.lang.Exception ako je zadat id grada, a grad sa tim id-em ne postoji u bazi.
     */
    private void povezGrad(FizickoLice fl, Long gradId) throws Exception {
        if (gradId != null) {
            fl.setGrad(gradRepository.findById(gradId));
        }
    }
}
