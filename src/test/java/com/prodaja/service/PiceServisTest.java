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

import com.prodaja.dto.impl.PiceDto;
import com.prodaja.entity.impl.Pice;
import com.prodaja.mapper.impl.PiceMapper;
import com.prodaja.repository.impl.PiceRepository;

@ExtendWith(MockitoExtension.class)
class PiceServisTest {

	@Mock
	private PiceRepository repository;

	@Mock
	private PiceMapper mapper;

	@InjectMocks
	private PiceServis servis;

	private Pice pice;
	private PiceDto piceDto;

	@BeforeEach
	void setUp() {
		pice = new Pice(1L, "Kola", 120.0, LocalDate.now().plusDays(10));
		piceDto = new PiceDto(1L, "Kola", 120.0, LocalDate.now().plusDays(10));
	}

	@Test
	void testFindAll() {
		when(repository.findAll()).thenReturn(List.of(pice));
		when(mapper.toDto(pice)).thenReturn(piceDto);

		List<PiceDto> rezultat = servis.findAll();

		assertEquals(1, rezultat.size());
		assertEquals("Kola", rezultat.get(0).getNaziv());
		verify(repository).findAll();
	}

	@Test
	void testFindById() throws Exception {
		when(repository.findById(1L)).thenReturn(pice);
		when(mapper.toDto(pice)).thenReturn(piceDto);

		PiceDto rezultat = servis.findById(1L);

		assertNotNull(rezultat);
		assertEquals("Kola", rezultat.getNaziv());
		verify(repository).findById(1L);
	}

	@Test
	void testFindByIdNePostoji() throws Exception {
		when(repository.findById(99L)).thenThrow(new Exception("Pice nije pronadjeno"));

		Exception e = assertThrows(Exception.class, () -> servis.findById(99L));
		assertEquals("Pice nije pronadjeno", e.getMessage());
	}

	@Test
	void testCreate() {
		when(mapper.toEntity(piceDto)).thenReturn(pice);
		when(mapper.toDto(pice)).thenReturn(piceDto);

		PiceDto rezultat = servis.create(piceDto);

		assertNotNull(rezultat);
		assertNull(pice.getId());
		verify(repository).save(pice);
	}

	@Test
	void testUpdate() {
		when(mapper.toEntity(piceDto)).thenReturn(pice);
		when(mapper.toDto(pice)).thenReturn(piceDto);

		PiceDto rezultat = servis.update(piceDto);

		assertNotNull(rezultat);
		verify(repository).save(pice);
	}

	@Test
	void testDelete() {
		servis.delete(1L);
		verify(repository).deleteById(1L);
	}
}
