package com.prodaja.entity.impl;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GradTest {
	public Grad grad;
	@BeforeEach
	void setUp() throws Exception {
		grad = new Grad();
	}

	@AfterEach
	void tearDown() throws Exception {
		grad = null;
	}

	@Test
	void testGrad() {
		
		assertNotNull(grad);
		
	}
	@Test
	void testGradParam() {
		grad = new Grad(Long.parseLong("1"),"Beograd");
		assertNotNull(grad);
		assertEquals(1L, grad.getId());
		assertEquals("Beograd", grad.getNaziv());
		
	}
	
	@Test
	void testGradParamId() {
	    grad = new Grad(5L);
	    assertNotNull(grad);
	    assertEquals(5L, grad.getId());
	    assertNull(grad.getNaziv());  
	}
	
	@Test
	void testSetId() {
		
		grad.setId(20L);
		assertEquals(20L, grad.getId());	
	}
	
	@Test
	void testSetNaziv() {
		
		grad.setNaziv("Beograd");
		assertEquals("Beograd", grad.getNaziv());	
	}

	@Test
	void testSetNazivNull() {
		
		assertThrows(java.lang.NullPointerException.class,
				()-> grad.setNaziv(null));	
	}
	
	@Test
	void testSetNazivBlank() {
		
		assertThrows(java.lang.IllegalArgumentException.class,
				()-> grad.setNaziv(""));	
	}
	
	@Test
	void testSetNazivBlankSpace() {
		
		assertThrows(java.lang.IllegalArgumentException.class,
				()-> grad.setNaziv(" "));	
	}
	
	@Test
	void testSetNazivPredugacak() {
		
		assertThrows(java.lang.IllegalArgumentException.class,
				()-> grad.setNaziv("a".repeat(101)));	
	}
	
	@Test
	void testSetNaziv100() {
	    String naziv = "a".repeat(100);   
	    grad.setNaziv(naziv);
	    assertEquals(naziv, grad.getNaziv());
	}
	
	@Test
	void testSetKupci() {
		
		 Kupac k1 = new FizickoLice(1L, "Andrej", "Dr", "066666667", grad, "1234567890123");
		    Kupac k2 = new PravnoLice(2L, "Ana", "An", "0611234567", grad,
		                              "123456789", "12345678", "Firma doo");

		    List<Kupac> kupci = List.of(k1, k2);
		    grad.setKupci(kupci);

		    assertEquals(kupci, grad.getKupci());
		    assertTrue(grad.getKupci().contains(k1));
		    assertTrue(grad.getKupci().contains(k2));
		    assertTrue(grad.getKupci().size() == 2);
	}
	
}
