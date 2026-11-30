package principal;

import controlador.JuegoControlador;

public class Principal {
    public static void main(String[] args) {
        JuegoControlador juego = new JuegoControlador();
        juego.iniciarJuego();
    }
}