package com.prodaja.entity.impl;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class StrucnaSpremaTest {
	public StrucnaSprema ss;

	@BeforeEach
	void setUp() throws Exception {
		ss = new StrucnaSprema();
	}

	@AfterEach
	void tearDown() throws Exception {
		ss = null;
	}

	@Test
	void testStrucnaSprema() {
		assertNotNull(ss);
	}

	@Test
	void testStrucnaSpremaParam() {
		ss = new StrucnaSprema(1L, "Diploma", "Sertifikat");
		assertNotNull(ss);
		assertEquals(1L, ss.getId());
		assertEquals("Diploma", ss.getNaziv());
		assertEquals("Sertifikat", ss.getSertifikat());
	}

	@Test
	void testStrucnaSpremaParamId() {
		ss = new StrucnaSprema(5L);
		assertNotNull(ss);
		assertEquals(5L, ss.getId());
		assertNull(ss.getNaziv());
	}

	@Test
	void testSetId() {
		ss.setId(20L);
		assertEquals(20L, ss.getId());
	}

	@Test
	void testSetNaziv() {
		ss.setNaziv("Diploma");
		assertEquals("Diploma", ss.getNaziv());
	}

	@Test
	void testSetNazivNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> ss.setNaziv(null));
	}

	@Test
	void testSetNazivBlank() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> ss.setNaziv(""));
	}

	@Test
	void testSetNazivBlankSpace() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> ss.setNaziv(" "));
	}

	@Test
	void testSetNazivPredugacak() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> ss.setNaziv("a".repeat(101)));
	}

	@Test
	void testSetNaziv100() {
		String naziv = "a".repeat(100);
		ss.setNaziv(naziv);
		assertEquals(naziv, ss.getNaziv());
	}

	@Test
	void testSetSertifikat() {
		ss.setSertifikat("Master");
		assertEquals("Master", ss.getSertifikat());
	}

	@Test
	void testSetSertifikatNull() {
		ss.setSertifikat(null);
		assertNull(ss.getSertifikat());
	}
}
