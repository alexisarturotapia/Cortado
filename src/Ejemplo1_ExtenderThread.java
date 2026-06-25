/**
 * EJEMPLO 1: Crear un hilo extendiendo la clase Thread.
 *
 * Para crear un hilo de esta forma:
 *   1. Se crea una clase que EXTIENDE Thread.
 *   2. Se sobrescribe el método run() con el código que queremos
 *      que se ejecute en paralelo.
 *   3. Se crea un objeto de esa clase y se llama a start() (NO a run()).
 *
 * IMPORTANTE: si llamas a run() directamente, el código se ejecuta de
 * forma normal en el hilo actual, SIN crear un hilo nuevo. Solo start()
 * crea un hilo real del sistema operativo.
 */
public class Ejemplo1_ExtenderThread extends Thread {

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Hilo secundario - paso " + i +
                    " (ejecutado por: " + Thread.currentThread().getName() + ")");
            try {
                Thread.sleep(200); // pausa de 200 ms para simular trabajo
            } catch (InterruptedException e) {
                System.out.println("El hilo fue interrumpido");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Inicio del programa - hilo principal: " +
                Thread.currentThread().getName());

        Ejemplo1_ExtenderThread miHilo = new Ejemplo1_ExtenderThread();
        miHilo.start(); // crea y arranca el hilo (llama internamente a run())

        // El hilo principal sigue su propio camino, en paralelo:
        for (int i = 1; i <= 5; i++) {
            System.out.println("Hilo principal - paso " + i);
        }

        System.out.println("Fin del método main (los hilos pueden seguir corriendo)");
    }
}
