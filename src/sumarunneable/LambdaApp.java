package sumarunneable;

public class LambdaApp {

    public static void main(String[] args) {

        // Runnable 1: Instancia para ejecutar el ejercicio de Sumas
        Runnable appSumas = () -> SumaParesLambda.main(args);

        // Runnable 2: Instancia para ejecutar el juego de Preguntas
        Runnable appPreguntas = () -> PreguntasLambda.main(args);

        // Convertir a Hilos
        Thread hiloApp1 = new Thread(appSumas);
        Thread hiloApp2 = new Thread(appPreguntas);

        try {

            System.out.println("  EJECUTANDO APLICACIÓN 1: SUMA PARES/IMPARES\n");

            hiloApp1.start();
            hiloApp1.join();

            System.out.println("  EJECUTANDO APLICACIÓN 2: PREGUNTAS\n");

            hiloApp2.start();
            hiloApp2.join();

        } catch (InterruptedException e) {
            System.err.println("Ocurrió un error interrumpiendo las aplicaciones: " + e.getMessage());
        }

        System.out.println("Todas las tareas han finalizado correctamente.");
    }
}