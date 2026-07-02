package com.prodaja.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.prodaja.dto.impl.RacunDto;
import com.prodaja.entity.impl.FizickoLice;
import com.prodaja.entity.impl.Kupac;
import com.prodaja.entity.impl.Prodavac;
import com.prodaja.entity.impl.Racun;
import com.prodaja.mapper.impl.RacunMapper;
import com.prodaja.repository.impl.KupacRepository;
import com.prodaja.repository.impl.ProdavacRepository;
import com.prodaja.repository.impl.RacunRepository;

@ExtendWith(MockitoExtension.class)
class RacunServisTest {

	@Mock
	private RacunRepository repository;

	@Mock
	private RacunMapper mapper;

	@Mock
	private ProdavacRepository prodavacRepository;

	@Mock
	private KupacRepository kupacRepository;

	@InjectMocks
	private RacunServis servis;

	private Racun racun;
	private RacunDto racunDto;
	private Prodavac prodavac;
	private Kupac kupac;

	@BeforeEach
	void setUp() {
		prodavac = new Prodavac(1L);
		kupac = new FizickoLice(1L, "Andrej", "Dr", "066666667", null, "1234567890123");
		racun = new Racun();
		racunDto = new RacunDto(1L, LocalDate.now(), 500.0, 1L, 1L);
	}

	@Test
	void testFindAll() {
		when(repository.findAll()).thenReturn(List.of(racun));
		when(mapper.toDto(racun)).thenReturn(racunDto);

		List<RacunDto> rezultat = servis.findAll();

		assertEquals(1, rezultat.size());
		verify(repository).findAll();
	}

	@Test
	void testFindById() throws Exception {
		when(repository.findById(1L)).thenReturn(racun);
		when(mapper.toDto(racun)).thenReturn(racunDto);

		RacunDto rezultat = servis.findById(1L);

		assertNotNull(rezultat);
		assertEquals(500.0, rezultat.getUkupanIznos());
		verify(repository).findById(1L);
	}

	@Test
	void testFindByIdNePostoji() throws Exception {
		when(repository.findById(99L)).thenThrow(new Exception("Racun nije pronadjen"));

		Exception e = assertThrows(Exception.class, () -> servis.findById(99L));
		assertEquals("Racun nije pronadjen", e.getMessage());
	}

	@Test
	void testCreate() throws Exception {
		when(mapper.toEntity(racunDto)).thenReturn(racun);
		when(prodavacRepository.findById(1L)).thenReturn(prodavac);
		when(kupacRepository.findById(1L)).thenReturn(kupac);
		when(mapper.toDto(racun)).thenReturn(racunDto);

		RacunDto rezultat = servis.create(racunDto);

		assertNotNull(rezultat);
		assertNull(racun.getId());
		assertEquals(prodavac, racun.getProdavac());
		assertEquals(kupac, racun.getKupac());
		verify(repository).save(racun);
	}

	@Test
	void testCreateKupacNePostoji() throws Exception {
		when(mapper.toEntity(racunDto)).thenReturn(racun);
		when(prodavacRepository.findById(1L)).thenReturn(prodavac);
		when(kupacRepository.findById(1L)).thenThrow(new Exception("Kupac nije pronadjen"));

		Exception e = assertThrows(Exception.class, () -> servis.create(racunDto));
		assertEquals("Kupac nije pronadjen", e.getMessage());
		verify(repository, never()).save(any());
	}

	@Test
	void testUpdate() throws Exception {
		when(mapper.toEntity(racunDto)).thenReturn(racun);
		when(prodavacRepository.findById(1L)).thenReturn(prodavac);
		when(kupacRepository.findById(1L)).thenReturn(kupac);
		when(mapper.toDto(racun)).thenReturn(racunDto);

		RacunDto rezultat = servis.update(racunDto);

		assertNotNull(rezultat);
		verify(repository).save(racun);
	}

	@Test
	void testDelete() {
		servis.delete(1L);
		verify(repository).deleteById(1L);
	}
}
