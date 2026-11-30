package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import modelo.Mina;

class MinaTest {

    @Test
    void constructorTest() {
        Mina mina = new Mina();
        assertFalse(mina.estaDescubierta());
        assertFalse(mina.tieneBandera());
    }

    @Test
    void representacionSinDescubrirTest() {
        Mina mina = new Mina();
        assertEquals('.', mina.getRepresentacion());
    }

    @Test
    void representacionConBanderaTest() {
        Mina mina = new Mina();
        mina.alternarBandera();
        assertEquals(' ', mina.getRepresentacion()); // ✅ Espacio, NO 'F'
    }

    @Test
    void representacionDescubiertaTest() {
        Mina mina = new Mina();
        mina.setDescubierta(true);
        assertEquals('X', mina.getRepresentacion());
    }

    @Test
    void esMinaTest() {
        Mina mina = new Mina();
        assertTrue(mina.esMina());
    }
}