package modelo;

public class ReglasJuego {

    // Representa las 4 direcciones de movimiento adyacente: 
    // Arriba (fila - 1), Derecha (columna + 1), Abajo (fila + 1), Izquierda (columna - 1)
    private final int[][] DIRECCIONES = {
        {-1, 0}, // Arriba (Subir)
        {0, 1},  // Derecha (Al lado)
        {1, 0},  // Abajo (Bajar)
        {0, -1}  // Izquierda (Al lado)
    };

    /**
     * Regla Principal: Verifica si el agua puede fluir desde el inicio hasta el desagüe
     * respetando la adyacencia (subir, bajar, lados) y el sentido de las flechas.
     */
    public boolean validarCaminoVictoria(Tablero tablero, int filaInicio, int colInicio, int filaDesague, int colDesague) {
        int filas = tablero.getFilas();
        int columnas = tablero.getColumnas();
        boolean[][] visitados = new boolean[filas][columnas];

        return recorrerTuberias(tablero, filaInicio, colInicio, filaDesague, colDesague, visitados);
    }

    private boolean recorrerTuberias(Tablero tablero, int fActual, int cActual, int fDestino, int cDestino, boolean[][] visitados) {
        // Regla de Éxito: Si el agua llegó a las coordenadas del desagüe, el jugador ganó
        if (fActual == fDestino && cActual == cDestino) {
            System.out.println("¡Victoria! El agua se conectó correctamente al desagüe.");
            return true;
        }

        // Marcamos la celda actual como visitada por el agua
        visitados[fActual][cActual] = true;
        Celda celdaActual = tablero.getCelda(fActual, cActual);

        // Evaluamos los movimientos adyacentes (Subir, bajar, moverse a los lados)
        for (int i = 0; i < DIRECCIONES.length; i++) {
            int nuevaFila = fActual + DIRECCIONES[i][0];
            int nuevaColumna = cActual + DIRECCIONES[i][1];

            // 1. Validar límites: Que el movimiento no se salga de la pantalla
            if (nuevaFila >= 0 && nuevaFila < tablero.getFilas() && nuevaColumna >= 0 && nuevaColumna < tablero.getColumnas()) {
                
                if (!visitados[nuevaFila][nuevaColumna]) {
                    Celda celdaVecina = tablero.getCelda(nuevaFila, nuevaColumna);

                    if (celdaVecina != null) {
                        // Verificamos si el caño actual tiene salida hacia esa dirección
                        if (celdaActual.getConexiones()[i]) {
                            
                            // Calculamos la entrada simétrica en el caño vecino
                            int entradaVecino = (i + 2) % 4;

                            // Verificamos si el vecino está abierto para recibir el agua
                            if (celdaVecina.getConexiones()[entradaVecino]) {

                                // REGLA DE LAS FLECHAS: Si el vecino es direccional, el agua DEBE ir en su sentido
                                if (celdaVecina.isEsDireccional() && i != celdaVecina.getDireccionFlecha()) {
                                    System.out.println("¡GAME OVER! El agua derramada en Fila " + nuevaFila + ", Columna " + nuevaColumna + " por ir contra la flecha.");
                                    return false; // Se rompe el camino (Derrame)
                                }

                                // Si todo está bien, el agua avanza hacia la celda adyacente (recursión)
                                if (recorrerTuberias(tablero, nuevaFila, nuevaColumna, fDestino, cDestino, visitados)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false; // El agua se estancó y no llegó al desagüe
    }
}