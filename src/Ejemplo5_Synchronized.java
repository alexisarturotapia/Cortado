/**
 * EJEMPLO 5: Solucionar la condición de carrera con "synchronized".
 *
 * La palabra clave synchronized asegura que, mientras un hilo está
 * ejecutando el bloque/método marcado, NINGÚN OTRO hilo puede entrar a
 * ejecutar ese mismo bloque sobre el mismo objeto. Esto evita que se
 * "entrelacen" las operaciones de lectura/suma/escritura.
 *
 * Compara este resultado con el de Ejemplo4_CondicionDeCarrera: aquí el
 * resultado SIEMPRE va a ser exactamente el esperado.
 */
public class Ejemplo5_Synchronized {

    private static int contador = 0;

    // synchronized garantiza acceso exclusivo a este método, un hilo a la vez
    private static synchronized void incrementar() {
        contador++;
    }

    public static void main(String[] args) throws InterruptedException {
        int vecesPorHilo = 100_000;

        Runnable tarea = () -> {
            for (int i = 0; i < vecesPorHilo; i++) {
                incrementar();
            }
        };

        Thread hilo1 = new Thread(tarea);
        Thread hilo2 = new Thread(tarea);

        hilo1.start();
        hilo2.start();

        hilo1.join();
        hilo2.join();

        System.out.println("Valor esperado: " + (vecesPorHilo * 2));
        System.out.println("Valor real:     " + contador);
        System.out.println("(Con synchronized, siempre coinciden)");
    }
}
