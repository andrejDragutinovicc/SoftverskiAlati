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

import com.prodaja.dto.impl.PssDto;
import com.prodaja.entity.impl.Prodavac;
import com.prodaja.entity.impl.Pss;
import com.prodaja.entity.impl.StrucnaSprema;
import com.prodaja.mapper.impl.PssMapper;
import com.prodaja.repository.impl.ProdavacRepository;
import com.prodaja.repository.impl.PssRepository;
import com.prodaja.repository.impl.StrucnaSpremaRepository;

@ExtendWith(MockitoExtension.class)
class PssServisTest {

	@Mock
	private PssRepository repository;

	@Mock
	private PssMapper mapper;

	@Mock
	private ProdavacRepository prodavacRepository;

	@Mock
	private StrucnaSpremaRepository strucnaSpremaRepository;

	@InjectMocks
	private PssServis servis;

	private Pss pss;
	private PssDto pssDto;
	private Prodavac prodavac;
	private StrucnaSprema strucnaSprema;

	@BeforeEach
	void setUp() {
		prodavac = new Prodavac(1L);
		strucnaSprema = new StrucnaSprema(1L);
		pss = new Pss(1L, LocalDate.now(), prodavac, strucnaSprema);
		pssDto = new PssDto(1L, LocalDate.now(), 1L, 1L);
	}

	@Test
	void testFindAll() {
		when(repository.findAll()).thenReturn(List.of(pss));
		when(mapper.toDto(pss)).thenReturn(pssDto);

		List<PssDto> rezultat = servis.findAll();

		assertEquals(1, rezultat.size());
		verify(repository).findAll();
	}

	@Test
	void testFindById() throws Exception {
		when(repository.findById(1L)).thenReturn(pss);
		when(mapper.toDto(pss)).thenReturn(pssDto);

		PssDto rezultat = servis.findById(1L);

		assertNotNull(rezultat);
		assertEquals(1L, rezultat.getProdavacId());
		verify(repository).findById(1L);
	}

	@Test
	void testFindByIdNePostoji() throws Exception {
		when(repository.findById(99L)).thenThrow(new Exception("PSS zapis nije pronadjen"));

		Exception e = assertThrows(Exception.class, () -> servis.findById(99L));
		assertEquals("PSS zapis nije pronadjen", e.getMessage());
	}

	@Test
	void testCreate() throws Exception {
		when(mapper.toEntity(pssDto)).thenReturn(pss);
		when(prodavacRepository.findById(1L)).thenReturn(prodavac);
		when(strucnaSpremaRepository.findById(1L)).thenReturn(strucnaSprema);
		when(mapper.toDto(pss)).thenReturn(pssDto);

		PssDto rezultat = servis.create(pssDto);

		assertNotNull(rezultat);
		assertNull(pss.getId());
		assertEquals(prodavac, pss.getProdavac());
		assertEquals(strucnaSprema, pss.getStrucnaSprema());
		verify(repository).save(pss);
	}

	@Test
	void testCreateProdavacNePostoji() throws Exception {
		when(mapper.toEntity(pssDto)).thenReturn(pss);
		when(prodavacRepository.findById(1L)).thenThrow(new Exception("Prodavac nije pronadjen"));

		Exception e = assertThrows(Exception.class, () -> servis.create(pssDto));
		assertEquals("Prodavac nije pronadjen", e.getMessage());
		verify(repository, never()).save(any());
	}

	@Test
	void testUpdate() throws Exception {
		when(mapper.toEntity(pssDto)).thenReturn(pss);
		when(prodavacRepository.findById(1L)).thenReturn(prodavac);
		when(strucnaSpremaRepository.findById(1L)).thenReturn(strucnaSprema);
		when(mapper.toDto(pss)).thenReturn(pssDto);

		PssDto rezultat = servis.update(pssDto);

		assertNotNull(rezultat);
		verify(repository).save(pss);
	}

	@Test
	void testDelete() {
		servis.delete(1L);
		verify(repository).deleteById(1L);
	}
}
