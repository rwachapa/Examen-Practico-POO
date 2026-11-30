package vista;

import modelo.Casilla;
import modelo.Tablero;

public class ConsolaVista {

    public void mostrarTablero(Tablero tablero) {
        System.out.println("\n    1 2 3 4 5 6 7 8 9 10");
        System.out.println("   ----------------------");
        
        for (int i = 0; i < Tablero.TAMANO; i++) {
            System.out.printf("%2d | ", (i + 1));
            for (int j = 0; j < Tablero.TAMANO; j++) {
                Casilla casilla = tablero.getCasilla(i, j);
                System.out.print(casilla.getRepresentacion() + " ");
            }
            System.out.println("|");
        }
        System.out.println("   ----------------------\n");
    }

    public void mostrarBienvenida() {
        System.out.println("========================================");
        System.out.println("       🎮 JUEGO DE BUSCAMINAS 🎮        ");
        System.out.println("========================================");
        System.out.println("Objetivo: Descubre todas las casillas sin");
        System.out.println("minas. Evita pisar las minas! 💣\n");
        System.out.println("Símbolos: ■=Cubierta  V=Vacía  🚩=Bandera");
        System.out.println("Números = minas cercanas  X=Mina\n");
    }

    public void mostrarDerrota() {
        System.out.println("\n💥 ¡BOOM! Encontraste una mina. ¡PERDISTE! 💣\n");
    }

    public void mostrarVictoria() {
        System.out.println("\n🎉 ¡FELICIDADES! Descubriste todo. ¡GANASTE! 🏆\n");
    }

    public void mostrarInstrucciones() {
        System.out.println("=== INSTRUCCIONES ===");
        System.out.println("Abrir casilla  → escribe: fila columna");
        System.out.println("Poner/quitar 🚩 → escribe: fila columna b");
        System.out.println("Guardar partida → escribe: s");
        System.out.println("Salir          → escribe: 0 0");
        System.out.print("Tu movimiento: ");
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}