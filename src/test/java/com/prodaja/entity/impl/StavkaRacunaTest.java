package com.prodaja.entity.impl;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class StavkaRacunaTest {
	public StavkaRacuna stavka;
	public Racun racun;
	public Pice pice;

	@BeforeEach
	void setUp() throws Exception {
		racun = new Racun(1L);
		pice = new Pice(1L);
		stavka = new StavkaRacuna();
	}

	@AfterEach
	void tearDown() throws Exception {
		stavka = null;
		racun = null;
		pice = null;
	}

	@Test
	void testStavkaRacuna() {
		assertNotNull(stavka);
	}

	@Test
	void testStavkaRacunaParam() {
		stavka = new StavkaRacuna(1L, 1, 5, 100.0, 500.0, racun, pice);
		assertNotNull(stavka);
		assertEquals(1L, stavka.getId());
		assertEquals(1, stavka.getRb());
		assertEquals(5, stavka.getKolicina());
		assertEquals(100.0, stavka.getProdajnaCena());
		assertEquals(500.0, stavka.getProdajnaVrednost());
		assertEquals(racun, stavka.getRacun());
		assertEquals(pice, stavka.getPice());
	}

	@Test
	void testSetId() {
		stavka.setId(20L);
		assertEquals(20L, stavka.getId());
	}

	@Test
	void testSetRb() {
		stavka.setRb(3);
		assertEquals(3, stavka.getRb());
	}

	@Test
	void testSetRbNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> stavka.setRb(null));
	}

	@Test
	void testSetRbNula() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> stavka.setRb(0));
	}

	@Test
	void testSetRbNegativan() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> stavka.setRb(-1));
	}

	@Test
	void testSetKolicina() {
		stavka.setKolicina(5);
		assertEquals(5, stavka.getKolicina());
	}

	@Test
	void testSetKolicinaNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> stavka.setKolicina(null));
	}

	@Test
	void testSetKolicinaNula() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> stavka.setKolicina(0));
	}

	@Test
	void testSetKolicinaNegativna() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> stavka.setKolicina(-1));
	}

	@Test
	void testSetProdajnaCena() {
		stavka.setProdajnaCena(100.0);
		assertEquals(100.0, stavka.getProdajnaCena());
	}

	@Test
	void testSetProdajnaCenaNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> stavka.setProdajnaCena(null));
	}

	@Test
	void testSetProdajnaCenaNula() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> stavka.setProdajnaCena(0.0));
	}

	@Test
	void testSetProdajnaCenaNegativna() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> stavka.setProdajnaCena(-1.0));
	}

	@Test
	void testSetProdajnaVrednost() {
		stavka.setProdajnaVrednost(500.0);
		assertEquals(500.0, stavka.getProdajnaVrednost());
	}

	@Test
	void testSetProdajnaVrednostNula() {
		stavka.setProdajnaVrednost(0.0);
		assertEquals(0.0, stavka.getProdajnaVrednost());
	}

	@Test
	void testSetProdajnaVrednostNull() {
		stavka.setProdajnaVrednost(null);
		assertNull(stavka.getProdajnaVrednost());
	}

	@Test
	void testSetProdajnaVrednostNegativna() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> stavka.setProdajnaVrednost(-1.0));
	}

	@Test
	void testSetRacun() {
		stavka.setRacun(racun);
		assertEquals(racun, stavka.getRacun());
	}

	@Test
	void testSetRacunNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> stavka.setRacun(null));
	}

	@Test
	void testSetPice() {
		stavka.setPice(pice);
		assertEquals(pice, stavka.getPice());
	}

	@Test
	void testSetPiceNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> stavka.setPice(null));
	}
}
