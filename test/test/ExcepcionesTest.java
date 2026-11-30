package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import modelo.excepciones.CasillaFueraDeRangoException;
import modelo.excepciones.CasillaYaDescubiertaException;

class ExcepcionesTest {

    @Test
    void excepcionFueraDeRangoMensajeTest() {
        CasillaFueraDeRangoException ex = new CasillaFueraDeRangoException("Posición fuera del tablero");
        assertEquals("Posición fuera del tablero", ex.getMessage());
    }

    @Test
    void excepcionYaDescubiertaMensajeTest() {
        CasillaYaDescubiertaException ex = new CasillaYaDescubiertaException("La casilla ya está descubierta");
        assertEquals("La casilla ya está descubierta", ex.getMessage());
    }
}