/**
 * EJEMPLO 3: Lanzar varios hilos a la vez y esperarlos con join().
 *
 * join() hace que el hilo que lo llama (en este caso, el "main") se
 * detenga hasta que el hilo sobre el que se llamó termine su ejecución.
 *
 * Esto es útil cuando necesitas que TODAS las tareas paralelas terminen
 * antes de continuar (por ejemplo, antes de mostrar un resultado final).
 */
public class Ejemplo3_MultiplesHilos {

    public static void main(String[] args) throws InterruptedException {
        Thread[] hilos = new Thread[4];

        for (int i = 0; i < hilos.length; i++) {
            final int numero = i + 1;
            hilos[i] = new Thread(() -> {
                System.out.println("Hilo " + numero + " iniciando trabajo...");
                try {
                    Thread.sleep(300L * numero); // cada hilo tarda distinto
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("Hilo " + numero + " terminó su trabajo.");
            });
            hilos[i].start();
        }

        // Esperamos a que todos los hilos terminen antes de seguir
        for (Thread h : hilos) {
            h.join();
        }

        System.out.println("Todos los hilos terminaron. Continúa el main.");
    }
}
