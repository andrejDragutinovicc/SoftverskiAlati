package com.prodaja.entity.impl;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Kupac je apstraktna klasa pa se ne moze instancirati direktno.
 * Zajednicki atributi se testiraju preko konkretne podklase FizickoLice.
 */
class KupacTest {
	public Kupac kupac;
	public Grad grad;

	@BeforeEach
	void setUp() throws Exception {
		grad = new Grad(1L, "Beograd");
		kupac = new FizickoLice();
	}

	@AfterEach
	void tearDown() throws Exception {
		kupac = null;
		grad = null;
	}

	@Test
	void testKupac() {
		assertNotNull(kupac);
	}

	@Test
	void testSetId() {
		kupac.setId(20L);
		assertEquals(20L, kupac.getId());
	}

	@Test
	void testSetIme() {
		kupac.setIme("Andrej");
		assertEquals("Andrej", kupac.getIme());
	}

	@Test
	void testSetImeNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> kupac.setIme(null));
	}

	@Test
	void testSetImeBlank() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> kupac.setIme(""));
	}

	@Test
	void testSetImeBlankSpace() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> kupac.setIme(" "));
	}

	@Test
	void testSetImePredugacko() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> kupac.setIme("a".repeat(51)));
	}

	@Test
	void testSetIme50() {
		String ime = "a".repeat(50);
		kupac.setIme(ime);
		assertEquals(ime, kupac.getIme());
	}

	@Test
	void testSetPrezime() {
		kupac.setPrezime("Dragutinovic");
		assertEquals("Dragutinovic", kupac.getPrezime());
	}

	@Test
	void testSetPrezimeNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> kupac.setPrezime(null));
	}

	@Test
	void testSetPrezimeBlank() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> kupac.setPrezime(""));
	}

	@Test
	void testSetPrezimeBlankSpace() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> kupac.setPrezime(" "));
	}

	@Test
	void testSetPrezimePredugacko() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> kupac.setPrezime("a".repeat(51)));
	}

	@Test
	void testSetBrojTelefona() {
		kupac.setBrojTelefona("066666667");
		assertEquals("066666667", kupac.getBrojTelefona());
	}

	@Test
	void testSetBrojTelefonaNull() {
		kupac.setBrojTelefona(null);
		assertNull(kupac.getBrojTelefona());
	}

	@Test
	void testSetBrojTelefonaNeispravan() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> kupac.setBrojTelefona("abc"));
	}

	@Test
	void testSetBrojTelefonaKratak() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> kupac.setBrojTelefona("123"));
	}

	@Test
	void testSetGrad() {
		kupac.setGrad(grad);
		assertEquals(grad, kupac.getGrad());
	}

	@Test
	void testSetGradNull() {
		kupac.setGrad(null);
		assertNull(kupac.getGrad());
	}

	@Test
	void testSetRacuni() {
		Racun r1 = new Racun(1L);
		Racun r2 = new Racun(2L);
		List<Racun> racuni = List.of(r1, r2);
		kupac.setRacuni(racuni);
		assertEquals(racuni, kupac.getRacuni());
		assertTrue(kupac.getRacuni().size() == 2);
	}
}
