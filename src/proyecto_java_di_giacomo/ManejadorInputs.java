package proyecto_java_di_giacomo;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import modelo.Tablero;
import modelo.Celda;

public class ManejadorInputs extends MouseAdapter {

    private Tablero tablero;
    // Definimos cuánto mide cada caño en píxeles en la pantalla
    private final int TAMANIO_CELDA = 50; 

    public ManejadorInputs(Tablero tablero) {
        this.tablero = tablero;
    }

    // 1. CONTROL DEL MOUSE (Simula el táctil para los caños)
    @Override
    public void mousePressed(MouseEvent e) {
        // Obtenemos los píxeles donde el usuario hizo clic
        int mouseX = e.getX();
        int mouseY = e.getY();

        // Convertimos los píxeles a coordenadas de nuestra matriz (Fila y Columna)
        int columna = mouseX / TAMANIO_CELDA;
        int fila = mouseY / TAMANIO_CELDA;

        // Verificamos que el clic esté dentro de los límites del tablero
        if (fila >= 0 && fila < tablero.getFilas() && columna >= 0 && columna < tablero.getColumnas()) {
            Celda celdaClickeada = tablero.getCelda(fila, columna);
            
            if (celdaClickeada != null) {
                celdaClickeada.rotar(); // ¡La celda lógica rota 90 grados!
                System.out.println("Se rotó la celda en la posición: Fila " + fila + ", Columna " + columna);
                
                // NOTA: Acá más adelante llamarás a repaint() para que la pantalla se vuelva a dibujar
            }
        }
    }

    // 2. CONTROL DEL TECLADO (Para mover al personaje en el futuro)
    // Usamos una clase interna para no mezclar todo en el mismo método
    public KeyAdapter getControlTeclado() {
        return new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int tecla = e.getKeyCode();

                if (tecla == KeyEvent.VK_LEFT || tecla == KeyEvent.VK_A) {
                    System.out.println("Personaje se mueve a la IZQUIERDA");
                    // Aquí modificarás la posX de tu personaje
                }
                if (tecla == KeyEvent.VK_RIGHT || tecla == KeyEvent.VK_D) {
                    System.out.println("Personaje se mueve a la DERECHA");
                    // Aquí modificarás la posX de tu personaje
                }
                if (tecla == KeyEvent.VK_SPACE) {
                    System.out.println("Personaje interactúa con el objeto (Lavarropas/Canilla)");
                }
            }
        };
    }
}