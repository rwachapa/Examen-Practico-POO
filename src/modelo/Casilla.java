package modelo;

public abstract class Casilla {
    protected boolean descubierta;
    protected boolean bandera;

    public Casilla() {
        this.descubierta = false;
        this.bandera = false;
    }

    public boolean estaDescubierta() {
        return descubierta;
    }

    public void setDescubierta(boolean descubierta) {
        this.descubierta = descubierta;
    }

    public boolean tieneBandera() {
        return bandera;
    }

    public void alternarBandera() {
        if (!descubierta) {
            this.bandera = !bandera;
        }
    }

    public abstract char getRepresentacion();
    public abstract boolean esMina();
}