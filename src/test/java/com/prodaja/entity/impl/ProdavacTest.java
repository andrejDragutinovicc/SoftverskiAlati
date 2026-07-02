package com.prodaja.entity.impl;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProdavacTest {
	public Prodavac prodavac;

	@BeforeEach
	void setUp() throws Exception {
		prodavac = new Prodavac();
	}

	@AfterEach
	void tearDown() throws Exception {
		prodavac = null;
	}

	@Test
	void testProdavac() {
		assertNotNull(prodavac);
	}

	@Test
	void testProdavacParam() {
		prodavac = new Prodavac(1L, "Pera", "Peric", "pera123", "sifra123", 50000);
		assertNotNull(prodavac);
		assertEquals(1L, prodavac.getId());
		assertEquals("Pera", prodavac.getIme());
		assertEquals("Peric", prodavac.getPrezime());
		assertEquals("pera123", prodavac.getKorisnickoIme());
		assertEquals("sifra123", prodavac.getSifra());
		assertEquals(50000, prodavac.getPlata());
	}

	@Test
	void testProdavacParamId() {
		prodavac = new Prodavac(5L);
		assertNotNull(prodavac);
		assertEquals(5L, prodavac.getId());
		assertNull(prodavac.getIme());
	}

	@Test
	void testSetId() {
		prodavac.setId(20L);
		assertEquals(20L, prodavac.getId());
	}

	@Test
	void testSetIme() {
		prodavac.setIme("Pera");
		assertEquals("Pera", prodavac.getIme());
	}

	@Test
	void testSetImeNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> prodavac.setIme(null));
	}

	@Test
	void testSetImeBlank() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> prodavac.setIme(""));
	}

	@Test
	void testSetImeBlankSpace() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> prodavac.setIme(" "));
	}

	@Test
	void testSetImePredugacko() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> prodavac.setIme("a".repeat(51)));
	}

	@Test
	void testSetIme50() {
		String ime = "a".repeat(50);
		prodavac.setIme(ime);
		assertEquals(ime, prodavac.getIme());
	}

	@Test
	void testSetPrezime() {
		prodavac.setPrezime("Peric");
		assertEquals("Peric", prodavac.getPrezime());
	}

	@Test
	void testSetPrezimeNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> prodavac.setPrezime(null));
	}

	@Test
	void testSetPrezimeBlank() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> prodavac.setPrezime(""));
	}

	@Test
	void testSetPrezimeBlankSpace() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> prodavac.setPrezime(" "));
	}

	@Test
	void testSetPrezimePredugacko() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> prodavac.setPrezime("a".repeat(51)));
	}

	@Test
	void testSetKorisnickoIme() {
		prodavac.setKorisnickoIme("pera123");
		assertEquals("pera123", prodavac.getKorisnickoIme());
	}

	@Test
	void testSetKorisnickoImeNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> prodavac.setKorisnickoIme(null));
	}

	@Test
	void testSetKorisnickoImeKratko() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> prodavac.setKorisnickoIme("abc"));
	}

	@Test
	void testSetKorisnickoImeGranica4() {
		prodavac.setKorisnickoIme("abcd");
		assertEquals("abcd", prodavac.getKorisnickoIme());
	}

	@Test
	void testSetKorisnickoImePredugacko() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> prodavac.setKorisnickoIme("a".repeat(51)));
	}

	@Test
	void testSetSifra() {
		prodavac.setSifra("sifra123");
		assertEquals("sifra123", prodavac.getSifra());
	}

	@Test
	void testSetSifraNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> prodavac.setSifra(null));
	}

	@Test
	void testSetSifraKratka() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> prodavac.setSifra("abc"));
	}

	@Test
	void testSetSifraGranica6() {
		prodavac.setSifra("abcdef");
		assertEquals("abcdef", prodavac.getSifra());
	}

	@Test
	void testSetSifraPredugacka() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> prodavac.setSifra("a".repeat(101)));
	}

	@Test
	void testSetPlata() {
		prodavac.setPlata(50000);
		assertEquals(50000, prodavac.getPlata());
	}

	@Test
	void testSetPlataNula() {
		prodavac.setPlata(0);
		assertEquals(0, prodavac.getPlata());
	}

	@Test
	void testSetPlataNull() {
		prodavac.setPlata(null);
		assertNull(prodavac.getPlata());
	}

	@Test
	void testSetPlataNegativna() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> prodavac.setPlata(-1));
	}

	@Test
	void testSetRacuni() {
		Racun r1 = new Racun(1L);
		Racun r2 = new Racun(2L);
		List<Racun> racuni = List.of(r1, r2);
		prodavac.setRacuni(racuni);
		assertEquals(racuni, prodavac.getRacuni());
		assertTrue(prodavac.getRacuni().size() == 2);
	}
}
