package com.prodaja.entity.impl;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PssTest {
	public Pss pss;
	public Prodavac prodavac;
	public StrucnaSprema strucnaSprema;

	@BeforeEach
	void setUp() throws Exception {
		prodavac = new Prodavac(1L);
		strucnaSprema = new StrucnaSprema(1L);
		pss = new Pss();
	}

	@AfterEach
	void tearDown() throws Exception {
		pss = null;
		prodavac = null;
		strucnaSprema = null;
	}

	@Test
	void testPss() {
		assertNotNull(pss);
	}

	@Test
	void testPssParam() {
		LocalDate datum = LocalDate.now();
		pss = new Pss(1L, datum, prodavac, strucnaSprema);
		assertNotNull(pss);
		assertEquals(1L, pss.getId());
		assertEquals(datum, pss.getDatum());
		assertEquals(prodavac, pss.getProdavac());
		assertEquals(strucnaSprema, pss.getStrucnaSprema());
	}

	@Test
	void testSetId() {
		pss.setId(20L);
		assertEquals(20L, pss.getId());
	}

	@Test
	void testSetDatum() {
		LocalDate datum = LocalDate.now().minusDays(5);
		pss.setDatum(datum);
		assertEquals(datum, pss.getDatum());
	}

	@Test
	void testSetDatumDanas() {
		LocalDate datum = LocalDate.now();
		pss.setDatum(datum);
		assertEquals(datum, pss.getDatum());
	}

	@Test
	void testSetDatumNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> pss.setDatum(null));
	}

	@Test
	void testSetDatumBuducnost() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> pss.setDatum(LocalDate.now().plusDays(1)));
	}

	@Test
	void testSetProdavac() {
		pss.setProdavac(prodavac);
		assertEquals(prodavac, pss.getProdavac());
	}

	@Test
	void testSetProdavacNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> pss.setProdavac(null));
	}

	@Test
	void testSetStrucnaSprema() {
		pss.setStrucnaSprema(strucnaSprema);
		assertEquals(strucnaSprema, pss.getStrucnaSprema());
	}

	@Test
	void testSetStrucnaSpremaNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> pss.setStrucnaSprema(null));
	}
}
