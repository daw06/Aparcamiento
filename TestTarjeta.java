import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TestTarjeta {
	Tarjeta tarjeta = new Tarjeta();
	@Test
	void CP1() {
		String resultadoEsperado = "La tarjeta de color bronce de tarjeta1 tiene 0 posiciones";
		String resultadoObtenido = tarjeta.Fidelizacion('B', 0, 0, "tarjeta1");
		assertEquals(resultadoEsperado, resultadoObtenido);
	}

	@Test
	void CP2() {
		String resultadoEsperado = "La tarjeta de color plata de tarjeta2 tiene 0 posiciones";
		String resultadoObtenido = tarjeta.Fidelizacion('P', 0, 0, "tarjeta2");
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
	
	@Test
	void CP3() {
		String resultadoEsperado = "La tarjeta de color oro de tarjeta3 tiene 0 posiciones";
		String resultadoObtenido = tarjeta.Fidelizacion('O', 0, 0, "tarjeta3");
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
	
	@Test
	void CP4() {
		String resultadoEsperado = "La tarjeta de color blanco de tarjeta4 tiene 0 posiciones";
		String resultadoObtenido = tarjeta.Fidelizacion('A', 0, 0, "tarjeta4");
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
	
	@Test
	void CP5() {
		String resultadoEsperado = "La tarjeta de color bronce de tarjeta5 tiene 0 posiciones";
		String resultadoObtenido = tarjeta.Fidelizacion('B', 1, 0, "tarjeta5");
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
	
	@Test
	void CP6() {
		String resultadoEsperado = "La tarjeta de color bronce de tarjeta6 tiene 1 posiciones";
		String resultadoObtenido = tarjeta.Fidelizacion('B', 1, 1, "tarjeta6");
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
}
