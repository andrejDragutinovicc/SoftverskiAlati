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
import com.prodaja.dto.impl.KupacDto;
import com.prodaja.entity.impl.FizickoLice;
import com.prodaja.entity.impl.Kupac;
import com.prodaja.mapper.impl.KupacMapper;
import com.prodaja.repository.impl.KupacRepository;

/**
 * KupacServis nema create/update (kupac se dodaje preko FizickoLice/PravnoLice servisa),
 * pa se testiraju samo findAll, findById i delete. Kupac je apstraktan pa se koristi
 * konkretna podklasa FizickoLice.
 */
@ExtendWith(MockitoExtension.class)
class KupacServisTest {

	@Mock
	private KupacRepository repository;

	@Mock
	private KupacMapper mapper;

	@InjectMocks
	private KupacServis servis;

	private Kupac kupac;
	private KupacDto kupacDto;

	@BeforeEach
	void setUp() {
		kupac = new FizickoLice(1L, "Andrej", "Dr", "066666667", null, "1234567890123");
		kupacDto = new FizickoLiceDto(1L, "Andrej", "Dr", "066666667", null, "1234567890123");
	}

	@Test
	void testFindAll() {
		when(repository.findAll()).thenReturn(List.of(kupac));
		when(mapper.toDto(kupac)).thenReturn(kupacDto);

		List<KupacDto> rezultat = servis.findAll();

		assertEquals(1, rezultat.size());
		assertEquals("Andrej", rezultat.get(0).getIme());
		verify(repository).findAll();
	}

	@Test
	void testFindById() throws Exception {
		when(repository.findById(1L)).thenReturn(kupac);
		when(mapper.toDto(kupac)).thenReturn(kupacDto);

		KupacDto rezultat = servis.findById(1L);

		assertNotNull(rezultat);
		assertEquals("Andrej", rezultat.getIme());
		verify(repository).findById(1L);
	}

	@Test
	void testFindByIdNePostoji() throws Exception {
		when(repository.findById(99L)).thenThrow(new Exception("Kupac nije pronadjen"));

		Exception e = assertThrows(Exception.class, () -> servis.findById(99L));
		assertEquals("Kupac nije pronadjen", e.getMessage());
	}

	@Test
	void testDelete() {
		servis.delete(1L);
		verify(repository).deleteById(1L);
	}
}
