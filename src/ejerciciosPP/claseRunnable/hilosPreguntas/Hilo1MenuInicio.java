package ejerciciosPP.claseRunnable.hilosPreguntas;

import java.util.Scanner;

public class Hilo1MenuInicio implements Runnable{
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void run() {
        System.out.println("\t J U E G O    D E     P R E G U N T A S\n");
        System.out.println("1. Empezar cuestionario");
        System.out.println("2. Salir");
        System.out.print("Opción: ");

        if (scanner.hasNextInt()) {
            int opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el salto de línea residual (\n)

            switch (opcion) {
                case 1:
                    System.out.println("\nIniciando cuestionario \n");

                    Hilo2Preguntas h2 = new Hilo2Preguntas();
                    Thread hilo2 = new Thread(h2);

                    // Pasamos tanto el Runnable h2 como el objeto hilo2 a Hilo 3
                    Hilo3Contar h3 = new Hilo3Contar(h2, hilo2);
                    Thread hilo3 = new Thread(h3);

                    hilo2.start();
                    hilo3.start();
                    break;

                case 2:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida. Programa finalizado.");
                    break;
            }
        } else {
            System.out.println("Entrada inválida. Debe ser un número.");
        }
    }
}