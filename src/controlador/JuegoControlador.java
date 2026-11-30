package controlador;

import modelo.Tablero;
import modelo.excepciones.CasillaFueraDeRangoException;
import modelo.excepciones.CasillaYaDescubiertaException;
import vista.ConsolaVista;
import util.ArchivoManager;

import java.util.InputMismatchException;
import java.util.Scanner;

public class JuegoControlador {
    private Tablero modelo;
    private ConsolaVista vista;
    private ArchivoManager archivoManager;
    private Scanner scanner;

    public JuegoControlador() {
        modelo = new Tablero();
        vista = new ConsolaVista();
        archivoManager = new ArchivoManager();
        scanner = new Scanner(System.in);
    }

    public void iniciarJuego() {
        vista.mostrarBienvenida();

        while (!modelo.isJuegoTerminado()) {
            vista.mostrarTablero(modelo);
            vista.mostrarInstrucciones();

            try {
                if (scanner.hasNextInt()) {
                    int fila = scanner.nextInt();
                    
                    if (fila == 0) {
                        System.out.println("Saliendo del juego...");
                        break;
                    }
                    
                    if (!scanner.hasNextInt()) {
                        System.out.println("Por favor, ingresa también la columna.");
                        scanner.next();
                        continue;
                    }
                    
                    int columna = scanner.nextInt();
                    
                    // Convertir a índices del arreglo (10x10)
                    int filaReal = fila - 1;
                    int columnaReal = columna - 1;
                    
                    // Verificar si hay opción de bandera
                    String opcion = "";
                    if (scanner.hasNext()) {
                        opcion = scanner.next();
                    }
                    
                    if (opcion.equalsIgnoreCase("b")) {
                        try {
                            modelo.alternarBandera(filaReal, columnaReal);
                        } catch (CasillaFueraDeRangoException e) {
                            vista.mostrarMensaje("⚠️ " + e.getMessage());
                        }
                    } else {
                        try {
                            modelo.descubrirCasilla(filaReal, columnaReal);
                            
                            // Verificar derrota
                            if (modelo.isJuegoTerminado()) {
                                vista.mostrarTablero(modelo);
                                vista.mostrarDerrota();
                                break;
                            }
                            
                            // Verificar victoria
                            if (modelo.verificarVictoria()) {
                                vista.mostrarTablero(modelo);
                                vista.mostrarVictoria();
                                break;
                            }
                            
                        } catch (CasillaFueraDeRangoException | CasillaYaDescubiertaException e) {
                            vista.mostrarMensaje("⚠️ " + e.getMessage());
                        }
                    }
                    
                } else {
                    String entrada = scanner.next();
                    
                    if (entrada.equalsIgnoreCase("s")) {
                        String estado = generarEstadoParaGuardar();
                        archivoManager.guardarEstado(estado);
                    } else if (entrada.equalsIgnoreCase("c")) {
                        String cargado = archivoManager.cargarEstado();
                        if (cargado != null) {
                            System.out.println("📄 Estado cargado:\n" + cargado);
                        } else {
                            System.out.println("📄 No hay partida guardada.");
                        }
                    } else {
                        System.out.println("❌ Entrada no válida. Intenta de nuevo.");
                    }
                }
                
            } catch (InputMismatchException e) {
                System.out.println("❌ Error: Debes ingresar números válidos. Intenta de nuevo.");
                scanner.next(); // Limpiar entrada incorrecta
            }
        }
        
        scanner.close();
        System.out.println("\nJuego finalizado. ¡Gracias por jugar! 😊");
    }

    private String generarEstadoParaGuardar() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ESTADO DEL BUSCAMINAS ===\n");
        sb.append("Tamaño: ").append(Tablero.TAMANO).append("x").append(Tablero.TAMANO).append("\n");
        sb.append("Minas totales: ").append(Tablero.TOTAL_MINAS).append("\n");
        sb.append("Juego en curso: ").append(!modelo.isJuegoTerminado() ? "Sí" : "No").append("\n");
        sb.append("Fecha: ").append(java.time.LocalDateTime.now()).append("\n");
        return sb.toString();
    }
}