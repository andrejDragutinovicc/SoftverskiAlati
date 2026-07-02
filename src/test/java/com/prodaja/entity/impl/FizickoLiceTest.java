package com.prodaja.entity.impl;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FizickoLiceTest {
	public FizickoLice fl;
	public Grad grad;

	@BeforeEach
	void setUp() throws Exception {
		grad = new Grad(1L, "Beograd");
		fl = new FizickoLice();
	}

	@AfterEach
	void tearDown() throws Exception {
		fl = null;
		grad = null;
	}

	@Test
	void testFizickoLice() {
		assertNotNull(fl);
	}

	@Test
	void testFizickoLiceParam() {
		fl = new FizickoLice(1L, "Andrej", "Dr", "066666667", grad, "1234567890123");
		assertNotNull(fl);
		assertEquals(1L, fl.getId());
		assertEquals("Andrej", fl.getIme());
		assertEquals("Dr", fl.getPrezime());
		assertEquals("066666667", fl.getBrojTelefona());
		assertEquals(grad, fl.getGrad());
		assertEquals("1234567890123", fl.getJmbg());
	}

	@Test
	void testSetId() {
		fl.setId(20L);
		assertEquals(20L, fl.getId());
	}

	@Test
	void testSetJmbg() {
		fl.setJmbg("1234567890123");
		assertEquals("1234567890123", fl.getJmbg());
	}

	@Test
	void testSetJmbgNull() {
		assertThrows(java.lang.NullPointerException.class,
				() -> fl.setJmbg(null));
	}

	@Test
	void testSetJmbgKratak() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> fl.setJmbg("123"));
	}

	@Test
	void testSetJmbgPredugacak() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> fl.setJmbg("12345678901234"));
	}

	@Test
	void testSetJmbgSlova() {
		assertThrows(java.lang.IllegalArgumentException.class,
				() -> fl.setJmbg("abcdefghijklm"));
	}
}
