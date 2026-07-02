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

import com.prodaja.dto.impl.ProdavacDto;
import com.prodaja.entity.impl.Prodavac;
import com.prodaja.mapper.impl.ProdavacMapper;
import com.prodaja.repository.impl.ProdavacRepository;

@ExtendWith(MockitoExtension.class)
class ProdavacServisTest {

	@Mock
	private ProdavacRepository repository;

	@Mock
	private ProdavacMapper mapper;

	@InjectMocks
	private ProdavacServis servis;

	private Prodavac prodavac;
	private ProdavacDto prodavacDto;

	@BeforeEach
	void setUp() {
		prodavac = new Prodavac(1L, "Pera", "Peric", "pera123", "sifra123", 50000);
		prodavacDto = new ProdavacDto(1L, "Pera", "Peric", "pera123", "sifra123", 50000);
	}

	@Test
	void testFindAll() {
		when(repository.findAll()).thenReturn(List.of(prodavac));
		when(mapper.toDto(prodavac)).thenReturn(prodavacDto);

		List<ProdavacDto> rezultat = servis.findAll();

		assertEquals(1, rezultat.size());
		assertEquals("Pera", rezultat.get(0).getIme());
		verify(repository).findAll();
	}

	@Test
	void testFindById() throws Exception {
		when(repository.findById(1L)).thenReturn(prodavac);
		when(mapper.toDto(prodavac)).thenReturn(prodavacDto);

		ProdavacDto rezultat = servis.findById(1L);

		assertNotNull(rezultat);
		assertEquals("Pera", rezultat.getIme());
		verify(repository).findById(1L);
	}

	@Test
	void testFindByIdNePostoji() throws Exception {
		when(repository.findById(99L)).thenThrow(new Exception("Prodavac nije pronadjen"));

		Exception e = assertThrows(Exception.class, () -> servis.findById(99L));
		assertEquals("Prodavac nije pronadjen", e.getMessage());
	}

	@Test
	void testCreate() {
		when(mapper.toEntity(prodavacDto)).thenReturn(prodavac);
		when(mapper.toDto(prodavac)).thenReturn(prodavacDto);

		ProdavacDto rezultat = servis.create(prodavacDto);

		assertNotNull(rezultat);
		assertNull(prodavac.getId());
		verify(repository).save(prodavac);
	}

	@Test
	void testUpdate() {
		when(mapper.toEntity(prodavacDto)).thenReturn(prodavac);
		when(mapper.toDto(prodavac)).thenReturn(prodavacDto);

		ProdavacDto rezultat = servis.update(prodavacDto);

		assertNotNull(rezultat);
		verify(repository).save(prodavac);
	}

	@Test
	void testDelete() {
		servis.delete(1L);
		verify(repository).deleteById(1L);
	}
}
