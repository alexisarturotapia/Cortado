import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * EJEMPLO 6: ExecutorService — la forma moderna de manejar hilos.
 *
 * Crear un Thread nuevo por cada tarea es costoso (consume memoria y
 * tiempo del sistema operativo). Si tienes muchas tareas pequeñas, es
 * mucho más eficiente usar un "pool" (grupo) de hilos que se reutilizan.
 *
 * ExecutorService administra ese pool por ti:
 *   - Tú solo le entregas tareas (submit / execute).
 *   - Él decide en qué hilo del pool se ejecuta cada una.
 *   - Al final, hay que cerrarlo con shutdown().
 */
public class Ejemplo6_ExecutorService {

    public static void main(String[] args) throws InterruptedException {
        // Creamos un pool fijo de 3 hilos
        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 6; i++) {
            final int numeroTarea = i;
            executor.execute(() -> {
                System.out.println("Ejecutando tarea " + numeroTarea +
                        " en " + Thread.currentThread().getName());
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        // Le decimos que no aceptará más tareas nuevas
        executor.shutdown();

        // Esperamos hasta 5 segundos a que terminen las tareas en curso
        executor.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Todas las tareas fueron procesadas. Fin del programa.");
    }
}
