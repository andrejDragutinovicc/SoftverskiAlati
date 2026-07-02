package com.prodaja.entity.impl;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PravnoLiceTest {
	public PravnoLice pl;
	public Grad grad;

	@BeforeEach
	void setUp() throws Exception {
		grad = new Grad(1L, "Beograd");
		pl = new PravnoLice();
	}

	@AfterEach
	void tearDown() throws Exception {
		pl = null;
		grad = null;
	}

	@Test
	void testPravnoLice() {
		assertNotNull(pl);
	}

	@Test
	void testPravnoLiceParam() {
		pl = new PravnoLice(1L, "Ana", "An", "0611234567", grad,
				"123456789", "12345678", "Firma doo");
		assertNotNull(pl);
		assertEquals(1L, pl.getId());
		assertEquals("Ana", pl.getIme());
		assertEquals("An", pl.getPrezime());
		assertEquals("0611234567", pl.getBrojTelefona());
		assertEquals(grad, pl.getGrad());
		assertEquals("123456789", pl.getPib());
		assertEquals("12345678", pl.getMaticniBroj());
		assertEquals("Firma doo", pl.getNazivFirme());
	}

	@Test
	void testSetId() {
		pl.setId(20L);
		assertEquals(20L, pl.getId());
	}

	@Test
	void testSetPib() {
		pl.setPib("123456789");
		assertEquals("123456789", pl.getPib());
	}

	@Test
	void testSetPib8Cifara() {
		pl.setPib("12345678");
		assertEquals("12345678", pl.getPib());
	}

	@Test
	void testSetPibNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> pl.setPib(null));
	}

	@Test
	void testSetPibKratak() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> pl.setPib("1234567"));
	}

	@Test
	void testSetPibPredugacak() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> pl.setPib("1234567890"));
	}

	@Test
	void testSetPibSlova() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> pl.setPib("abcdefgh"));
	}

	@Test
	void testSetMaticniBroj() {
		pl.setMaticniBroj("12345678");
		assertEquals("12345678", pl.getMaticniBroj());
	}

	@Test
	void testSetMaticniBrojNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> pl.setMaticniBroj(null));
	}

	@Test
	void testSetMaticniBrojKratak() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> pl.setMaticniBroj("1234567"));
	}

	@Test
	void testSetMaticniBrojPredugacak() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> pl.setMaticniBroj("123456789"));
	}

	@Test
	void testSetMaticniBrojSlova() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> pl.setMaticniBroj("abcdefgh"));
	}

	@Test
	void testSetNazivFirme() {
		pl.setNazivFirme("Firma doo");
		assertEquals("Firma doo", pl.getNazivFirme());
	}

	@Test
	void testSetNazivFirmeNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> pl.setNazivFirme(null));
	}

	@Test
	void testSetNazivFirmeBlank() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> pl.setNazivFirme(""));
	}

	@Test
	void testSetNazivFirmeBlankSpace() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> pl.setNazivFirme(" "));
	}

	@Test
	void testSetNazivFirmePredugacak() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> pl.setNazivFirme("a".repeat(121)));
	}

	@Test
	void testSetNazivFirme120() {
		String naziv = "a".repeat(120);
		pl.setNazivFirme(naziv);
		assertEquals(naziv, pl.getNazivFirme());
	}
}
