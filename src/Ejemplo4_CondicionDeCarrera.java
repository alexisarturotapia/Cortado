/**
 * EJEMPLO 4: Condición de carrera (race condition).
 *
 * Aquí dos hilos incrementan la MISMA variable "contador" 100,000 veces
 * cada uno. Uno esperaría que el resultado final fuera 200,000, pero
 * normalmente NO lo es, porque contador++ en realidad son TRES pasos:
 *   1. Leer el valor actual de contador.
 *   2. Sumarle 1.
 *   3. Guardar el nuevo valor.
 *
 * Si dos hilos hacen estos pasos "entrelazados" (uno lee antes de que el
 * otro guarde), se pierden incrementos. Esto se llama condición de carrera.
 *
 * Ejecuta este programa varias veces: vas a ver que el resultado cambia
 * y casi nunca es exactamente 200000.
 */
public class Ejemplo4_CondicionDeCarrera {

    private static int contador = 0;

    private static void incrementar() {
        contador++; // operación NO atómica: leer + sumar + guardar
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
        System.out.println("(Si no coinciden, acabas de ver una condición de carrera)");
    }
}
