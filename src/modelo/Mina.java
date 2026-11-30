package modelo;

public class Mina extends Casilla {

    @Override
    public char getRepresentacion() {
        if (descubierta) {
            return 'X';
        }
        if (bandera) {
            return ' ';
        }
        return '.';
    }

    @Override
    public boolean esMina() {
        return true;
    }
}