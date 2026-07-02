package com.prodaja.entity.impl;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PiceTest {
	public Pice pice;

	@BeforeEach
	void setUp() throws Exception {
		pice = new Pice();
	}

	@AfterEach
	void tearDown() throws Exception {
		pice = null;
	}

	@Test
	void testPice() {
		assertNotNull(pice);
	}

	@Test
	void testPiceParam() {
		LocalDate rok = LocalDate.now().plusDays(10);
		pice = new Pice(1L, "Kola", 120.0, rok);
		assertNotNull(pice);
		assertEquals(1L, pice.getId());
		assertEquals("Kola", pice.getNaziv());
		assertEquals(120.0, pice.getCenaPice());
		assertEquals(rok, pice.getRokTrajanja());
	}

	@Test
	void testPiceParamId() {
		pice = new Pice(5L);
		assertNotNull(pice);
		assertEquals(5L, pice.getId());
		assertNull(pice.getNaziv());
	}

	@Test
	void testSetId() {
		pice.setId(20L);
		assertEquals(20L, pice.getId());
	}

	@Test
	void testSetNaziv() {
		pice.setNaziv("Kola");
		assertEquals("Kola", pice.getNaziv());
	}

	@Test
	void testSetNazivNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> pice.setNaziv(null));
	}

	@Test
	void testSetNazivBlank() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> pice.setNaziv(""));
	}

	@Test
	void testSetNazivBlankSpace() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> pice.setNaziv(" "));
	}

	@Test
	void testSetNazivPredugacak() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> pice.setNaziv("a".repeat(101)));
	}

	@Test
	void testSetNaziv100() {
		String naziv = "a".repeat(100);
		pice.setNaziv(naziv);
		assertEquals(naziv, pice.getNaziv());
	}

	@Test
	void testSetCenaPice() {
		pice.setCenaPice(120.0);
		assertEquals(120.0, pice.getCenaPice());
	}

	@Test
	void testSetCenaPiceNula() {
		pice.setCenaPice(0.0);
		assertEquals(0.0, pice.getCenaPice());
	}

	@Test
	void testSetCenaPiceNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> pice.setCenaPice(null));
	}

	@Test
	void testSetCenaPiceNegativna() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> pice.setCenaPice(-1.0));
	}

	@Test
	void testSetRokTrajanja() {
		LocalDate rok = LocalDate.now().plusDays(5);
		pice.setRokTrajanja(rok);
		assertEquals(rok, pice.getRokTrajanja());
	}

	@Test
	void testSetRokTrajanjaDanas() {
		LocalDate rok = LocalDate.now();
		pice.setRokTrajanja(rok);
		assertEquals(rok, pice.getRokTrajanja());
	}

	@Test
	void testSetRokTrajanjaNull() {
		pice.setRokTrajanja(null);
		assertNull(pice.getRokTrajanja());
	}

	@Test
	void testSetRokTrajanjaProslost() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> pice.setRokTrajanja(LocalDate.now().minusDays(1)));
	}
}
