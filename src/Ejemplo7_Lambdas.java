/**
 * EJEMPLO 7: Crear hilos rápidamente usando lambdas (Java 8+).
 *
 * Como Runnable es una interfaz funcional (tiene un solo método: run()),
 * se puede usar una expresión lambda en vez de crear una clase aparte.
 * Esto hace el código mucho más corto para tareas simples.
 */
public class Ejemplo7_Lambdas {

    public static void main(String[] args) throws InterruptedException {

        // Forma larga (equivalente, solo para comparar):
        // Runnable tarea = new Runnable() {
        //     @Override
        //     public void run() {
        //         System.out.println("Hola desde un hilo");
        //     }
        // };

        // Forma corta con lambda:
        Thread hilo = new Thread(() -> {
            System.out.println("Hola desde " + Thread.currentThread().getName());
        });

        hilo.start();
        hilo.join(); // esperamos a que termine antes de seguir

        // También se pueden lanzar varios hilos lambda en una sola línea cada uno
        for (int i = 1; i <= 3; i++) {
            int id = i; // las lambdas necesitan variables efectivamente finales
            new Thread(() -> System.out.println("Hilo lambda #" + id)).start();
        }
    }
}
