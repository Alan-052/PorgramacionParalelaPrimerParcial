package GetSetPriority;

public class Mensaje {

    public static void main(String[] args) {
        // --- 1. Demostración de getPriority ---
        System.out.println("=== EJERCICIO 1: getPriority ===");
        Runnable tareaLectura = () -> {
            // Consulta la prioridad del hilo actual
            int prioridad = Thread.currentThread().getPriority();
            System.out.println("Consulta la prioridad de un hilo: " + prioridad + " (enviado por setPriority)");
        };

        Thread hilo1 = new Thread(tareaLectura);
        hilo1.start();

        try {
            hilo1.join(); // Esperar a que termine la primera parte
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // --- 2. Demostración de setPriority ---
        System.out.println("\n=== EJERCICIO 2: setPriority ===");
        Runnable texto1 = () -> System.out.println("Hola, Buenos días");
        Runnable texto2 = () -> System.out.println("Bienvenido");

        Thread hiloA = new Thread(texto1);
        Thread hiloB = new Thread(texto2);

        // Asignación de prioridades
        hiloA.setPriority(Thread.MAX_PRIORITY); // Prioridad 10
        hiloB.setPriority(Thread.MIN_PRIORITY); // Prioridad 1

        // Inicio de hilos
        hiloA.start();
        hiloB.start();
    }
}