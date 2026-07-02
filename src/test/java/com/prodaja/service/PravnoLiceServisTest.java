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

import com.prodaja.dto.impl.PravnoLiceDto;
import com.prodaja.entity.impl.Grad;
import com.prodaja.entity.impl.PravnoLice;
import com.prodaja.mapper.impl.PravnoLiceMapper;
import com.prodaja.repository.impl.GradRepository;
import com.prodaja.repository.impl.PravnoLiceRepository;

@ExtendWith(MockitoExtension.class)
class PravnoLiceServisTest {

	@Mock
	private PravnoLiceRepository repository;

	@Mock
	private PravnoLiceMapper mapper;

	@Mock
	private GradRepository gradRepository;

	@InjectMocks
	private PravnoLiceServis servis;

	private PravnoLice pl;
	private PravnoLiceDto plDto;
	private Grad grad;

	@BeforeEach
	void setUp() {
		grad = new Grad(1L, "Beograd");
		pl = new PravnoLice(1L, "Ana", "An", "0611234567", null, "123456789", "12345678", "Firma doo");
		plDto = new PravnoLiceDto(1L, "Ana", "An", "0611234567", 1L, "123456789", "12345678", "Firma doo");
	}

	@Test
	void testFindAll() {
		when(repository.findAll()).thenReturn(List.of(pl));
		when(mapper.toDto(pl)).thenReturn(plDto);

		List<PravnoLiceDto> rezultat = servis.findAll();

		assertEquals(1, rezultat.size());
		assertEquals("Firma doo", rezultat.get(0).getNazivFirme());
		verify(repository).findAll();
	}

	@Test
	void testFindById() throws Exception {
		when(repository.findById(1L)).thenReturn(pl);
		when(mapper.toDto(pl)).thenReturn(plDto);

		PravnoLiceDto rezultat = servis.findById(1L);

		assertNotNull(rezultat);
		assertEquals("123456789", rezultat.getPib());
		verify(repository).findById(1L);
	}

	@Test
	void testFindByIdNePostoji() throws Exception {
		when(repository.findById(99L)).thenThrow(new Exception("Pravno lice nije pronadjeno"));

		Exception e = assertThrows(Exception.class, () -> servis.findById(99L));
		assertEquals("Pravno lice nije pronadjeno", e.getMessage());
	}

	@Test
	void testCreate() throws Exception {
		when(mapper.toEntity(plDto)).thenReturn(pl);
		when(gradRepository.findById(1L)).thenReturn(grad);
		when(mapper.toDto(pl)).thenReturn(plDto);

		PravnoLiceDto rezultat = servis.create(plDto);

		assertNotNull(rezultat);
		assertNull(pl.getId());
		assertEquals(grad, pl.getGrad());
		verify(gradRepository).findById(1L);
		verify(repository).save(pl);
	}

	@Test
	void testCreateGradNePostoji() throws Exception {
		when(mapper.toEntity(plDto)).thenReturn(pl);
		when(gradRepository.findById(1L)).thenThrow(new Exception("Grad nije pronadjen"));

		Exception e = assertThrows(Exception.class, () -> servis.create(plDto));
		assertEquals("Grad nije pronadjen", e.getMessage());
		verify(repository, never()).save(any());
	}

	@Test
	void testUpdate() throws Exception {
		when(mapper.toEntity(plDto)).thenReturn(pl);
		when(gradRepository.findById(1L)).thenReturn(grad);
		when(mapper.toDto(pl)).thenReturn(plDto);

		PravnoLiceDto rezultat = servis.update(plDto);

		assertNotNull(rezultat);
		assertEquals(grad, pl.getGrad());
		verify(repository).save(pl);
	}

	@Test
	void testDelete() {
		servis.delete(1L);
		verify(repository).deleteById(1L);
	}
}
