package com.prodaja.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.prodaja.dto.impl.StavkaRacunaDto;
import com.prodaja.entity.impl.Pice;
import com.prodaja.entity.impl.Racun;
import com.prodaja.entity.impl.StavkaRacuna;
import com.prodaja.mapper.impl.StavkaRacunaMapper;
import com.prodaja.repository.impl.PiceRepository;
import com.prodaja.repository.impl.RacunRepository;
import com.prodaja.repository.impl.StavkaRacunaRepository;

@ExtendWith(MockitoExtension.class)
class StavkaRacunaServisTest {

	@Mock
	private StavkaRacunaRepository repository;

	@Mock
	private StavkaRacunaMapper mapper;

	@Mock
	private RacunRepository racunRepository;

	@Mock
	private PiceRepository piceRepository;

	@InjectMocks
	private StavkaRacunaServis servis;

	private StavkaRacuna stavka;
	private StavkaRacunaDto stavkaDto;
	private Racun racun;
	private Pice pice;

	@BeforeEach
	void setUp() {
		racun = new Racun(1L);
		pice = new Pice(1L);
		// prodajna cena i kolicina su postavljene da bi servis izracunao prodajnu vrednost
		stavka = new StavkaRacuna();
		stavka.setRb(1);
		stavka.setKolicina(5);
		stavka.setProdajnaCena(100.0);
		stavkaDto = new StavkaRacunaDto(1L, 1, 5, 100.0, null, 1L, 1L);
	}

	@Test
	void testFindAll() {
		when(repository.findAll()).thenReturn(List.of(stavka));
		when(mapper.toDto(stavka)).thenReturn(stavkaDto);

		List<StavkaRacunaDto> rezultat = servis.findAll();

		assertEquals(1, rezultat.size());
		verify(repository).findAll();
	}

	@Test
	void testFindById() throws Exception {
		when(repository.findById(1L)).thenReturn(stavka);
		when(mapper.toDto(stavka)).thenReturn(stavkaDto);

		StavkaRacunaDto rezultat = servis.findById(1L);

		assertNotNull(rezultat);
		assertEquals(5, rezultat.getKolicina());
		verify(repository).findById(1L);
	}

	@Test
	void testFindByIdNePostoji() throws Exception {
		when(repository.findById(99L)).thenThrow(new Exception("Stavka racuna nije pronadjena"));

		Exception e = assertThrows(Exception.class, () -> servis.findById(99L));
		assertEquals("Stavka racuna nije pronadjena", e.getMessage());
	}

	@Test
	void testCreate() throws Exception {
		when(mapper.toEntity(stavkaDto)).thenReturn(stavka);
		when(racunRepository.findById(1L)).thenReturn(racun);
		when(piceRepository.findById(1L)).thenReturn(pice);
		when(mapper.toDto(stavka)).thenReturn(stavkaDto);

		StavkaRacunaDto rezultat = servis.create(stavkaDto);

		assertNotNull(rezultat);
		assertNull(stavka.getId());
		assertEquals(racun, stavka.getRacun());
		assertEquals(pice, stavka.getPice());
		assertEquals(500.0, stavka.getProdajnaVrednost());   // 100.0 * 5 = 500.0
		verify(repository).save(stavka);
	}

	@Test
	void testCreateRacunNePostoji() throws Exception {
		when(mapper.toEntity(stavkaDto)).thenReturn(stavka);
		when(racunRepository.findById(1L)).thenThrow(new Exception("Racun nije pronadjen"));

		Exception e = assertThrows(Exception.class, () -> servis.create(stavkaDto));
		assertEquals("Racun nije pronadjen", e.getMessage());
		verify(repository, never()).save(any());
	}

	@Test
	void testUpdate() throws Exception {
		when(mapper.toEntity(stavkaDto)).thenReturn(stavka);
		when(racunRepository.findById(1L)).thenReturn(racun);
		when(piceRepository.findById(1L)).thenReturn(pice);
		when(mapper.toDto(stavka)).thenReturn(stavkaDto);

		StavkaRacunaDto rezultat = servis.update(stavkaDto);

		assertNotNull(rezultat);
		assertEquals(500.0, stavka.getProdajnaVrednost());
		verify(repository).save(stavka);
	}

	@Test
	void testDelete() {
		servis.delete(1L);
		verify(repository).deleteById(1L);
	}
}
