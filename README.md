# Hilos en Java — Proyecto de ejemplo

Este proyecto contiene varios programas pequeños e independientes que explican,
de forma progresiva, cómo funcionan los **hilos (threads)** en Java.

## ¿Qué es un hilo?

Un **hilo** es una unidad de ejecución dentro de un proceso. Un programa Java
normal corre en un único hilo (el `main`), pero se pueden crear hilos
adicionales para ejecutar tareas **en paralelo** (o "concurrentemente").

Usos típicos:
- Hacer varias tareas a la vez (descargar archivos, procesar datos).
- No bloquear la interfaz de usuario mientras se hace trabajo pesado.
- Aprovechar varios núcleos de CPU.

## Estructura de los ejemplos

| Archivo | Tema |
|---|---|
| `src/Ejemplo1_ExtenderThread.java` | Crear un hilo extendiendo `Thread` |
| `src/Ejemplo2_Runnable.java` | Crear un hilo implementando `Runnable` (forma recomendada) |
| `src/Ejemplo3_MultiplesHilos.java` | Lanzar varios hilos y esperarlos con `join()` |
| `src/Ejemplo4_CondicionDeCarrera.java` | El problema de la "race condition" sin sincronización |
| `src/Ejemplo5_Synchronized.java` | Solución usando `synchronized` |
| `src/Ejemplo6_ExecutorService.java` | Forma moderna: pool de hilos con `ExecutorService` |
| `src/Ejemplo7_Lambdas.java` | Crear hilos de forma corta con lambdas (Java 8+) |

## Cómo compilar y ejecutar

Cada archivo es independiente y tiene su propio `main`. Por ejemplo:

```bash
cd src
javac Ejemplo1_ExtenderThread.java
java Ejemplo1_ExtenderThread
```

Repite con cualquier otro archivo cambiando el nombre.

## Conceptos clave que vas a ver en el código

1. **`Thread` vs `Runnable`**: dos formas de definir "qué" va a ejecutar un hilo.
2. **`start()` vs `run()`**: `start()` crea un hilo real del sistema operativo y
   ejecuta `run()` en paralelo; llamar a `run()` directamente NO crea un hilo nuevo.
3. **`join()`**: hace que un hilo espere a que otro termine.
4. **Condición de carrera (*race condition*)**: cuando dos hilos modifican el
   mismo dato al mismo tiempo y el resultado depende del "orden de suerte"
   en que se ejecuten.
5. **`synchronized`**: palabra clave que asegura que solo un hilo a la vez
   pueda ejecutar un bloque de código, evitando condiciones de carrera.
6. **`ExecutorService`**: forma moderna y eficiente de manejar muchos hilos
   sin crear uno nuevo por cada tarea (usa un "pool" reutilizable).

## Orden recomendado de lectura

Ejemplo1 → Ejemplo2 → Ejemplo3 → Ejemplo4 → Ejemplo5 → Ejemplo6 → Ejemplo7
