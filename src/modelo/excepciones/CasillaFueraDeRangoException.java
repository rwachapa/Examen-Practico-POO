package modelo.excepciones;

public class CasillaFueraDeRangoException extends Exception {
    public CasillaFueraDeRangoException(String mensaje) {
        super(mensaje);
    }
}