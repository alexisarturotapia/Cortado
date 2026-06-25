/**
 * EJEMPLO 2: Crear un hilo implementando la interfaz Runnable.
 *
 * Esta es la forma RECOMENDADA en la práctica, porque:
 *   - Java no permite herencia múltiple, así que si tu clase ya extiende
 *     otra cosa, no podrías además extender Thread.
 *   - Separa "la tarea a ejecutar" (Runnable) de "el mecanismo de
 *     ejecución" (Thread), lo cual es más flexible y más fácil de testear.
 *
 * Pasos:
 *   1. Crear una clase que IMPLEMENTA Runnable.
 *   2. Implementar el método run().
 *   3. Pasar un objeto de esa clase al constructor de Thread.
 *   4. Llamar a start() sobre ese Thread.
 */
public class Ejemplo2_Runnable implements Runnable {

    private final String nombreTarea;

    public Ejemplo2_Runnable(String nombreTarea) {
        this.nombreTarea = nombreTarea;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("[" + nombreTarea + "] paso " + i +
                    " ejecutado en " + Thread.currentThread().getName());
            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) {
        Runnable tarea = new Ejemplo2_Runnable("Tarea-A");

        Thread hilo = new Thread(tarea, "MiHiloPersonalizado");
        hilo.start();

        System.out.println("El main sigue corriendo mientras el hilo trabaja...");
    }
}
