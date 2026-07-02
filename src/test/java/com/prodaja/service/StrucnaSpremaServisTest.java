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

import com.prodaja.dto.impl.StrucnaSpremaDto;
import com.prodaja.entity.impl.StrucnaSprema;
import com.prodaja.mapper.impl.StrucnaSpremaMapper;
import com.prodaja.repository.impl.StrucnaSpremaRepository;

@ExtendWith(MockitoExtension.class)
class StrucnaSpremaServisTest {

	@Mock
	private StrucnaSpremaRepository repository;

	@Mock
	private StrucnaSpremaMapper mapper;

	@InjectMocks
	private StrucnaSpremaServis servis;

	private StrucnaSprema ss;
	private StrucnaSpremaDto ssDto;

	@BeforeEach
	void setUp() {
		ss = new StrucnaSprema(1L, "Diploma", "Sertifikat");
		ssDto = new StrucnaSpremaDto(1L, "Diploma", "Sertifikat");
	}

	@Test
	void testFindAll() {
		when(repository.findAll()).thenReturn(List.of(ss));
		when(mapper.toDto(ss)).thenReturn(ssDto);

		List<StrucnaSpremaDto> rezultat = servis.findAll();

		assertEquals(1, rezultat.size());
		assertEquals("Diploma", rezultat.get(0).getNaziv());
		verify(repository).findAll();
	}

	@Test
	void testFindById() throws Exception {
		when(repository.findById(1L)).thenReturn(ss);
		when(mapper.toDto(ss)).thenReturn(ssDto);

		StrucnaSpremaDto rezultat = servis.findById(1L);

		assertNotNull(rezultat);
		assertEquals("Diploma", rezultat.getNaziv());
		verify(repository).findById(1L);
	}

	@Test
	void testFindByIdNePostoji() throws Exception {
		when(repository.findById(99L)).thenThrow(new Exception("Strucna sprema nije pronadjena"));

		Exception e = assertThrows(Exception.class, () -> servis.findById(99L));
		assertEquals("Strucna sprema nije pronadjena", e.getMessage());
	}

	@Test
	void testCreate() {
		when(mapper.toEntity(ssDto)).thenReturn(ss);
		when(mapper.toDto(ss)).thenReturn(ssDto);

		StrucnaSpremaDto rezultat = servis.create(ssDto);

		assertNotNull(rezultat);
		assertNull(ss.getId());
		verify(repository).save(ss);
	}

	@Test
	void testUpdate() {
		when(mapper.toEntity(ssDto)).thenReturn(ss);
		when(mapper.toDto(ss)).thenReturn(ssDto);

		StrucnaSpremaDto rezultat = servis.update(ssDto);

		assertNotNull(rezultat);
		verify(repository).save(ss);
	}

	@Test
	void testDelete() {
		servis.delete(1L);
		verify(repository).deleteById(1L);
	}
}
