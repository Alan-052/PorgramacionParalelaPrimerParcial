package sumarunneable;

public class SumaParesLambda {

    // Método que recibe parámetros y retorna la implementación Runnable en forma de Lambda
    public static Runnable crearTareaSuma(String etiqueta, int inicio, int fin, int paso) {
        return () -> {
            int suma = 0;
            for (int i = inicio; i <= fin; i += paso) {
                System.out.println(etiqueta + ": " + i);
                suma += i;
            }
            System.out.println("Suma " + etiqueta + ": " + suma + "\n");
        };
    }

    public static void main(String[] args) {
        // 1. Instancia de los Runnable pasando parámetros
        Runnable tareaPares = crearTareaSuma("Par", 0, 15, 2);
        Runnable tareaImpares = crearTareaSuma("Impar", 1, 15, 2);

        // 2. Convertir los Runnable en Hilos (Thread)
        Thread hiloPares = new Thread(tareaPares);
        Thread hiloImpares = new Thread(tareaImpares);

        try {
            // 3. Iniciar el primero y esperar a que termine con join()
            System.out.println("--- Iniciando Hilo Pares ---");
            hiloPares.start();
            hiloPares.join(); // Bloquea la ejecución del main hasta que hiloPares finalice

            // 4. Iniciar el segundo hilo una vez finalizado el primero
            System.out.println("--- Iniciando Hilo Impares ---");
            hiloImpares.start();
            hiloImpares.join();

        } catch (InterruptedException e) {
            System.err.println("Error en la ejecución de los hilos: " + e.getMessage());
        }

        System.out.println("Proceso de sumas completado.");
    }
}