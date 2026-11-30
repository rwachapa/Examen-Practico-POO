package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import modelo.Tablero;

class TableroTest {

    @Test
    void crearTableroTest() {
        Tablero tablero = new Tablero();
        assertNotNull(tablero);
        assertEquals(10, Tablero.TAMANO);
        assertEquals(10, Tablero.TOTAL_MINAS);
    }

    @Test
    void posicionValidaTest() {
        Tablero tablero = new Tablero();
        assertTrue(tablero.esPosicionValida(0, 0));   // Esquina superior izquierda
        assertTrue(tablero.esPosicionValida(9, 9));   // Esquina inferior derecha
        assertTrue(tablero.esPosicionValida(5, 5));  // Centro del tablero
    }

    @Test
    void posicionInvalidaTest() {
        Tablero tablero = new Tablero();
        assertFalse(tablero.esPosicionValida(-1, 0));  // Fila negativa
        assertFalse(tablero.esPosicionValida(0, -1));  // Columna negativa
        assertFalse(tablero.esPosicionValida(10, 0)); // Fila fuera de rango
        assertFalse(tablero.esPosicionValida(0, 10));  // Columna fuera de rango
    }

    @Test
    void obtenerCasillaTest() {
        Tablero tablero = new Tablero();
        assertNotNull(tablero.getCasilla(0, 0));
        assertNotNull(tablero.getCasilla(5, 5));
        assertNotNull(tablero.getCasilla(9, 9));
    }
}