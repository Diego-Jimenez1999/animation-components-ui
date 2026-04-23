package secureauth.components;

import java.awt.Component;
import java.awt.Point;

import javax.swing.Timer;

/**
 * <h2>DisplacementComponent</h2>
 * <p>Motor de animación lineal para componentes de la interfaz Swing.</p>
 * <p>Permite mover menús, botones o paneles en las cuatro direcciones cardinales
 * utilizando un {@link javax.swing.Timer} para asegurar la fluidez en el EDT.</p>
 * * @author Diego Alexander Gaviria Jimenez
 * @version 2.0
 */
public class ComponentAnimator {

    /**
     * Constructor por defecto.
     */
    public ComponentAnimator() {
    }

    /**
     * Define las direcciones permitidas para la animación.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    /**
     * Inicia una animación de desplazamiento sobre un componente.
     * * @param component El objeto {@link java.awt.Component} a animar.
     * @param direction Orientación del movimiento ({@link Direction}).
     * @param distance Recorrido total en píxeles.
     * @param speed Tiempo en milisegundos entre cada fotograma (menor es más rápido).
     * @param step Cantidad de píxeles que avanza por cada fotograma.
     * @return El {@link javax.swing.Timer} utilizado (útil para detener la animación externamente).
     * * @see <a href="https://github.com/tu-usuario/animacion_componentes">Documentación en GitHub</a>
     */
    public Timer animate(Component component, Direction direction, int distance, int speed, int step) {
        Point start = component.getLocation();
        Timer timer = new Timer(speed, null);

        timer.addActionListener(e -> {
            Point current = component.getLocation();

            switch (direction) {
                case UP -> {
                    if (current.y > start.y - distance) {
                        component.setLocation(current.x, current.y - step);
                    } else { stopTimer(timer); }
                }
                case DOWN -> {
                    if (current.y < start.y + distance) {
                        component.setLocation(current.x, current.y + step);
                    } else { stopTimer(timer); }
                }
                case LEFT -> {
                    if (current.x > start.x - distance) {
                        component.setLocation(current.x - step, current.y);
                    } else { stopTimer(timer); }
                }
                case RIGHT -> {
                    if (current.x < start.x + distance) {
                        component.setLocation(current.x + step, current.y);
                    } else { stopTimer(timer); }
                }
            }
        });

        timer.start();
        return timer;
    }

    /**
     * Finaliza la ejecución de un Timer si este se encuentra activo.
     * * @param timer El Timer a detener. No lanza error si el parámetro es {@code null}.
     */
    private void stopTimer(Timer timer) {
        if (timer != null && timer.isRunning()) {
            timer.stop();
        }
    }
}