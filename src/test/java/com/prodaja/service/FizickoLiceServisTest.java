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

import com.prodaja.dto.impl.FizickoLiceDto;
import com.prodaja.entity.impl.FizickoLice;
import com.prodaja.entity.impl.Grad;
import com.prodaja.mapper.impl.FizickoLiceMapper;
import com.prodaja.repository.impl.FizickoLiceRepository;
import com.prodaja.repository.impl.GradRepository;

@ExtendWith(MockitoExtension.class)
class FizickoLiceServisTest {

	@Mock
	private FizickoLiceRepository repository;

	@Mock
	private FizickoLiceMapper mapper;

	@Mock
	private GradRepository gradRepository;

	@InjectMocks
	private FizickoLiceServis servis;

	private FizickoLice fl;
	private FizickoLiceDto flDto;
	private Grad grad;

	@BeforeEach
	void setUp() {
		grad = new Grad(1L, "Beograd");
		fl = new FizickoLice(1L, "Andrej", "Dr", "066666667", null, "1234567890123");
		flDto = new FizickoLiceDto(1L, "Andrej", "Dr", "066666667", 1L, "1234567890123");
	}

	@Test
	void testFindAll() {
		when(repository.findAll()).thenReturn(List.of(fl));
		when(mapper.toDto(fl)).thenReturn(flDto);

		List<FizickoLiceDto> rezultat = servis.findAll();

		assertEquals(1, rezultat.size());
		assertEquals("Andrej", rezultat.get(0).getIme());
		verify(repository).findAll();
	}

	@Test
	void testFindById() throws Exception {
		when(repository.findById(1L)).thenReturn(fl);
		when(mapper.toDto(fl)).thenReturn(flDto);

		FizickoLiceDto rezultat = servis.findById(1L);

		assertNotNull(rezultat);
		assertEquals("1234567890123", rezultat.getJmbg());
		verify(repository).findById(1L);
	}

	@Test
	void testFindByIdNePostoji() throws Exception {
		when(repository.findById(99L)).thenThrow(new Exception("Fizicko lice nije pronadjeno"));

		Exception e = assertThrows(Exception.class, () -> servis.findById(99L));
		assertEquals("Fizicko lice nije pronadjeno", e.getMessage());
	}

	@Test
	void testCreate() throws Exception {
		when(mapper.toEntity(flDto)).thenReturn(fl);
		when(gradRepository.findById(1L)).thenReturn(grad);
		when(mapper.toDto(fl)).thenReturn(flDto);

		FizickoLiceDto rezultat = servis.create(flDto);

		assertNotNull(rezultat);
		assertNull(fl.getId());              // id postavljen na null
		assertEquals(grad, fl.getGrad());    // povezan sa gradom
		verify(gradRepository).findById(1L);
		verify(repository).save(fl);
	}

	@Test
	void testCreateGradNePostoji() throws Exception {
		when(mapper.toEntity(flDto)).thenReturn(fl);
		when(gradRepository.findById(1L)).thenThrow(new Exception("Grad nije pronadjen"));

		Exception e = assertThrows(Exception.class, () -> servis.create(flDto));
		assertEquals("Grad nije pronadjen", e.getMessage());
		verify(repository, never()).save(any());
	}

	@Test
	void testUpdate() throws Exception {
		when(mapper.toEntity(flDto)).thenReturn(fl);
		when(gradRepository.findById(1L)).thenReturn(grad);
		when(mapper.toDto(fl)).thenReturn(flDto);

		FizickoLiceDto rezultat = servis.update(flDto);

		assertNotNull(rezultat);
		assertEquals(grad, fl.getGrad());
		verify(repository).save(fl);
	}

	@Test
	void testDelete() {
		servis.delete(1L);
		verify(repository).deleteById(1L);
	}
}
