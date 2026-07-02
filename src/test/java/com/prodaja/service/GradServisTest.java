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

import com.prodaja.dto.impl.GradDto;
import com.prodaja.entity.impl.Grad;
import com.prodaja.mapper.impl.GradMapper;
import com.prodaja.repository.impl.GradRepository;


@ExtendWith(MockitoExtension.class)
class GradServisTest {

	@Mock
	private GradRepository repository;

	@Mock
	private GradMapper mapper;

	@InjectMocks
	private GradServis servis;

	private Grad grad;
	private GradDto gradDto;

	@BeforeEach
	void setUp() {
		grad = new Grad(1L, "Beograd");
		gradDto = new GradDto(1L, "Beograd");
	}

	@Test
	void testFindAll() {
		when(repository.findAll()).thenReturn(List.of(grad));
		when(mapper.toDto(grad)).thenReturn(gradDto);

		List<GradDto> rezultat = servis.findAll();

		assertEquals(1, rezultat.size());
		assertEquals("Beograd", rezultat.get(0).getNaziv());
		verify(repository).findAll();
	}

	@Test
	void testFindAllPrazna() {
		when(repository.findAll()).thenReturn(List.of());

		List<GradDto> rezultat = servis.findAll();

		assertTrue(rezultat.isEmpty());
		verify(repository).findAll();
	}

	@Test
	void testFindById() throws Exception {
		when(repository.findById(1L)).thenReturn(grad);
		when(mapper.toDto(grad)).thenReturn(gradDto);

		GradDto rezultat = servis.findById(1L);

		assertNotNull(rezultat);
		assertEquals(1L, rezultat.getId());
		assertEquals("Beograd", rezultat.getNaziv());
		verify(repository).findById(1L);
	}

	@Test
	void testFindByIdNePostoji() throws Exception {
		when(repository.findById(99L)).thenThrow(new Exception("Grad nije pronadjen"));

		Exception e = assertThrows(Exception.class, () -> servis.findById(99L));
		assertEquals("Grad nije pronadjen", e.getMessage());
	}

	@Test
	void testCreate() {
		when(mapper.toEntity(gradDto)).thenReturn(grad);
		when(mapper.toDto(grad)).thenReturn(gradDto);

		GradDto rezultat = servis.create(gradDto);

		assertNotNull(rezultat);
		assertEquals("Beograd", rezultat.getNaziv());
		assertNull(grad.getId());          // servis postavlja id na null pre snimanja
		verify(repository).save(grad);
	}

	@Test
	void testUpdate() {
		when(mapper.toEntity(gradDto)).thenReturn(grad);
		when(mapper.toDto(grad)).thenReturn(gradDto);

		GradDto rezultat = servis.update(gradDto);

		assertNotNull(rezultat);
		assertEquals("Beograd", rezultat.getNaziv());
		verify(repository).save(grad);
	}

	@Test
	void testDelete() {
		servis.delete(1L);

		verify(repository).deleteById(1L);
	}
}
