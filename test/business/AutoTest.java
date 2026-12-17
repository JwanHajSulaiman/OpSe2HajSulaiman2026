package business;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class AutoTest {

	@Test
	void testKonstruktor() {
		Auto auto = new Auto("E-AR-234", "Opel", "Corsa", 65,
				new String[] { "20261214_20261216", "20261217_20261222" });

		assertTrue(() -> auto.getKennzeichen().equals("E-AR-234"));
	}

	@Test
	void testKonstruktorOhneVermietungen() {
		Throwable exc = assertThrows(IllegalArgumentException.class, () -> new Auto("E-AR-234", "Opel", "Corsa", 65, null));
	}

}
