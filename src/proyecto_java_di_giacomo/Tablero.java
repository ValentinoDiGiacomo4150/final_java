package modelo;

public class Tablero {
    private Celda[][] grilla;
    private int filas;
    private int columnas;

    public Tablero(int filas, int columnas) {
        this.filas = filas;
        this.columnas = columnas;
        this.grilla = new Celda[filas][columnas];
        inicializarTableroVacio();
    }

    // Llena la grilla con caños por defecto para probar la estructura
    private void inicializarTableroVacio() {
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                // Creamos caños rectos horizontales por defecto (izquierda y derecha activos)
                grilla[f][c] = new Celda(false, true, false, true);
            }
        }
    }

    public Celda getCelda(int fila, int columna) {
        if (fila >= 0 && fila < filas && columna >= 0 && columna < columnas) {
            return grilla[fila][columna];
        }
        return null;
    }

    public int getFilas() { return filas; }
    public int getColumnas() { return columnas; }
}