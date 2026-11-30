package modelo;

public class CasillaSegura extends Casilla {
    private int minasAdyacentes;

    public CasillaSegura() {
        super();
        this.minasAdyacentes = 0;
    }

    public int getMinasAdyacentes() {
        return minasAdyacentes;
    }

    public void setMinasAdyacentes(int minasAdyacentes) {
        this.minasAdyacentes = minasAdyacentes;
    }

    @Override
    public char getRepresentacion() {
        if (!estaDescubierta()) {
            if (tieneBandera()) {
                return 'F';  // F = Bandera
            }
            return '-';      // Casilla cubierta
        }
        if (minasAdyacentes == 0) {
            return 'V';      // Casilla vacía
        }
        return String.valueOf(minasAdyacentes).charAt(0);
    }

    @Override
    public boolean esMina() {
        return false;
    }
}