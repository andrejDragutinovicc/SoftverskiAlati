package com.prodaja.entity.impl;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RacunTest {
	public Racun racun;
	public Prodavac prodavac;
	public Kupac kupac;

	@BeforeEach
	void setUp() throws Exception {
		prodavac = new Prodavac(1L);
		kupac = new FizickoLice(1L, "Andrej", "Dr", "066666667", null, "1234567890123");
		racun = new Racun();
	}

	@AfterEach
	void tearDown() throws Exception {
		racun = null;
		prodavac = null;
		kupac = null;
	}

	@Test
	void testRacun() {
		assertNotNull(racun);
	}

	@Test
	void testRacunParam() {
		LocalDate datum = LocalDate.now();
		racun = new Racun(1L, datum, 500.0, prodavac, kupac);
		assertNotNull(racun);
		assertEquals(1L, racun.getId());
		assertEquals(datum, racun.getDatum());
		assertEquals(500.0, racun.getUkupanIznos());
		assertEquals(prodavac, racun.getProdavac());
		assertEquals(kupac, racun.getKupac());
	}

	@Test
	void testRacunParamId() {
		racun = new Racun(5L);
		assertNotNull(racun);
		assertEquals(5L, racun.getId());
		assertNull(racun.getDatum());
	}

	@Test
	void testSetId() {
		racun.setId(20L);
		assertEquals(20L, racun.getId());
	}

	@Test
	void testSetDatum() {
		LocalDate datum = LocalDate.now().minusDays(5);
		racun.setDatum(datum);
		assertEquals(datum, racun.getDatum());
	}

	@Test
	void testSetDatumDanas() {
		LocalDate datum = LocalDate.now();
		racun.setDatum(datum);
		assertEquals(datum, racun.getDatum());
	}

	@Test
	void testSetDatumNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> racun.setDatum(null));
	}

	@Test
	void testSetDatumBuducnost() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> racun.setDatum(LocalDate.now().plusDays(1)));
	}

	@Test
	void testSetUkupanIznos() {
		racun.setUkupanIznos(500.0);
		assertEquals(500.0, racun.getUkupanIznos());
	}

	@Test
	void testSetUkupanIznosNula() {
		racun.setUkupanIznos(0.0);
		assertEquals(0.0, racun.getUkupanIznos());
	}

	@Test
	void testSetUkupanIznosNull() {
		racun.setUkupanIznos(null);
		assertNull(racun.getUkupanIznos());
	}

	@Test
	void testSetUkupanIznosNegativan() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> racun.setUkupanIznos(-1.0));
	}

	@Test
	void testSetProdavac() {
		racun.setProdavac(prodavac);
		assertEquals(prodavac, racun.getProdavac());
	}

	@Test
	void testSetProdavacNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> racun.setProdavac(null));
	}

	@Test
	void testSetKupac() {
		racun.setKupac(kupac);
		assertEquals(kupac, racun.getKupac());
	}

	@Test
	void testSetKupacNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> racun.setKupac(null));
	}

	@Test
	void testSetStavke() {
		StavkaRacuna s1 = new StavkaRacuna();
		s1.setId(1L);
		StavkaRacuna s2 = new StavkaRacuna();
		s2.setId(2L);
		List<StavkaRacuna> stavke = List.of(s1, s2);
		racun.setStavke(stavke);
		assertEquals(stavke, racun.getStavke());
		assertTrue(racun.getStavke().size() == 2);
	}
}
