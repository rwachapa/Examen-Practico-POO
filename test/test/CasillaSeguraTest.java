package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import modelo.CasillaSegura;

class CasillaSeguraTest {

    @Test
    void constructorInicialTest() {
        CasillaSegura casilla = new CasillaSegura();
        assertFalse(casilla.estaDescubierta());
        assertFalse(casilla.tieneBandera());
        assertEquals(0, casilla.getMinasAdyacentes());
    }

    @Test
    void setMinasAdyacentesTest() {
        CasillaSegura casilla = new CasillaSegura();
        casilla.setMinasAdyacentes(4);
        assertEquals(4, casilla.getMinasAdyacentes());
    }

    @Test
    void representacionCasillaCubiertaSinBanderaTest() {
        CasillaSegura casilla = new CasillaSegura();
        assertEquals('-', casilla.getRepresentacion());
    }

    @Test
    void representacionCasillaConBanderaTest() {
        CasillaSegura casilla = new CasillaSegura();
        casilla.alternarBandera(); // Ponemos bandera
        assertEquals('F', casilla.getRepresentacion());
    }

    @Test
    void representacionCasillaVaciaDescubiertaTest() {
        CasillaSegura casilla = new CasillaSegura();
        casilla.setDescubierta(true);
        assertEquals('V', casilla.getRepresentacion());
    }

    @Test
    void representacionConMinasAdyacentesTest() {
        CasillaSegura casilla = new CasillaSegura();
        casilla.setDescubierta(true);
        casilla.setMinasAdyacentes(3);
        assertEquals('3', casilla.getRepresentacion());
    }

    @Test
    void esMinaTest() {
        CasillaSegura casilla = new CasillaSegura();
        assertFalse(casilla.esMina());
    }
}