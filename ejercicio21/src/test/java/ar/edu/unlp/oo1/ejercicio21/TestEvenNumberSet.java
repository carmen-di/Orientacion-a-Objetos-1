package ar.edu.unlp.oo1.ejercicio21;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestEvenNumberSet {

	private EvenNumberSet pares;

	  @BeforeEach
	  void setUp() {
	    pares = new EvenNumberSet();
	    pares.add(11);
	    pares.add(4);
	    pares.add(6);
	    pares.add(7);
	    pares.add(4);
	    pares.add(9);
	  }
	  
	  @Test
	  public void testSize() {
	    assertEquals(2, pares.size());
	    assertNotEquals(6, pares.size());
	  }
	  
	  @Test
	  public void testAdd() {
	    assertFalse(pares.add(4));
	    assertTrue(pares.add(10));
	    assertFalse(pares.add(15));
	  }

}
