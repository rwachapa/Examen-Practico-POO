package modelo;

import java.util.Random;
import modelo.excepciones.CasillaFueraDeRangoException;
import modelo.excepciones.CasillaYaDescubiertaException;

public class Tablero {
    public static final int TAMANO = 10;
    public static final int TOTAL_MINAS = 10;
    private Casilla[][] casillas;
    private boolean juegoTerminado;

    public Tablero() {
        casillas = new Casilla[TAMANO][TAMANO];
        juegoTerminado = false;
        inicializarTablero();
        colocarMinas();
        calcularNumerosAdyacentes();
    }

    private void inicializarTablero() {
        for (int i = 0; i < TAMANO; i++) {
            for (int j = 0; j < TAMANO; j++) {
                casillas[i][j] = new CasillaSegura();
            }
        }
    }

    private void colocarMinas() {
        Random random = new Random();
        int minasColocadas = 0;
        while (minasColocadas < TOTAL_MINAS) {
            int fila = random.nextInt(TAMANO);
            int columna = random.nextInt(TAMANO);
            if (!(casillas[fila][columna] instanceof Mina)) {
                casillas[fila][columna] = new Mina();
                minasColocadas++;
            }
        }
    }

    private void calcularNumerosAdyacentes() {
        for (int i = 0; i < TAMANO; i++) {
            for (int j = 0; j < TAMANO; j++) {
                if (!casillas[i][j].esMina()) {
                    int contador = contarMinasAlrededor(i, j);
                    ((CasillaSegura) casillas[i][j]).setMinasAdyacentes(contador);
                }
            }
        }
    }

    private int contarMinasAlrededor(int fila, int columna) {
        int contador = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                int nuevaFila = fila + i;
                int nuevaColumna = columna + j;
                if (esPosicionValida(nuevaFila, nuevaColumna)) {
                    if (casillas[nuevaFila][nuevaColumna].esMina()) {
                        contador++;
                    }
                }
            }
        }
        return contador;
    }

    public boolean esPosicionValida(int fila, int columna) {
        return fila >= 0 && fila < TAMANO && columna >= 0 && columna < TAMANO;
    }

    public void descubrirCasilla(int fila, int columna) 
            throws CasillaFueraDeRangoException, CasillaYaDescubiertaException {
        
        if (!esPosicionValida(fila, columna)) {
            throw new CasillaFueraDeRangoException("Posición (" + (fila+1) + "," + (columna+1) + ") fuera del tablero.");
        }
        
        if (casillas[fila][columna].estaDescubierta()) {
            throw new CasillaYaDescubiertaException("Esta casilla ya ha sido descubierta.");
        }
        
        if (casillas[fila][columna].tieneBandera()) {
            return;
        }

        casillas[fila][columna].setDescubierta(true);

        if (casillas[fila][columna].esMina()) {
            juegoTerminado = true;
            return;
        }

        if (((CasillaSegura) casillas[fila][columna]).getMinasAdyacentes() == 0) {
            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; j++) {
                    int nuevaFila = fila + i;
                    int nuevaColumna = columna + j;
                    if (esPosicionValida(nuevaFila, nuevaColumna) 
                            && !casillas[nuevaFila][nuevaColumna].estaDescubierta()
                            && !casillas[nuevaFila][nuevaColumna].tieneBandera()) {
                        try {
                            descubrirCasilla(nuevaFila, nuevaColumna);
                        } catch (CasillaFueraDeRangoException | CasillaYaDescubiertaException e) {
                            // Ignorar, es parte de la recursión
                        }
                    }
                }
            }
        }
    }

    public void alternarBandera(int fila, int columna) throws CasillaFueraDeRangoException {
        if (!esPosicionValida(fila, columna)) {
            throw new CasillaFueraDeRangoException("Posición fuera del tablero.");
        }
        casillas[fila][columna].alternarBandera();
    }

    public boolean verificarVictoria() {
        for (int i = 0; i < TAMANO; i++) {
            for (int j = 0; j < TAMANO; j++) {
                if (!casillas[i][j].esMina() && !casillas[i][j].estaDescubierta()) {
                    return false;
                }
            }
        }
        return true;
    }

    public Casilla getCasilla(int fila, int columna) {
        return casillas[fila][columna];
    }

    public boolean isJuegoTerminado() {
        return juegoTerminado;
    }

    public void revelarTodasMinas() {
        for (int i = 0; i < TAMANO; i++) {
            for (int j = 0; j < TAMANO; j++) {
                if (casillas[i][j].esMina()) {
                    casillas[i][j].setDescubierta(true);
                }
            }
        }
    }
}