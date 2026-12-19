package sumarunneable;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;

public class PreguntasLambda {

    public static Runnable crearTareaCuestionario(int totalPreguntas, int segundosLimite, AtomicInteger contestadas) {
        return () -> {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

            System.out.println("HILO 2: Empezando cuestionario\n");
            System.out.println("(Tienes " + segundosLimite + " segundos por pregunta)");

            String[] preguntas = {
                    "¿Cuánto es 2 + 2?", "¿Capital de Francia?", "¿Color del cielo despejado?",
                    "¿Cuántos días tiene un año bisiesto?", "¿Símbolo químico del agua?",
                    "¿Planeta más cercano al Sol?", "¿Idioma oficial de México?",
                    "¿Cuántos lados tiene un triángulo?", "¿Continente donde está Egipto?",
                    "¿Mes que tiene 28 días?", "¿Gas que respiramos para vivir?",
                    "¿Autor de Don Quijote?", "¿Resultado de 5 x 5?",
                    "¿Animal considerado rey de la selva?", "¿Moneda oficial de EE. UU.?"
            };

            String[][] opciones = {
                    {"A) 3", "B) 4", "C) 5"}, {"A) Madrid", "B) París", "C) Roma"},
                    {"A) Azul", "B) Verde", "C) Rojo"}, {"A) 365", "B) 366", "C) 364"},
                    {"A) CO2", "B) H2O", "C) O2"}, {"A) Mercurio", "B) Venus", "C) Marte"},
                    {"A) Inglés", "B) Español", "C) Francés"}, {"A) 4", "B) 3", "C) 5"},
                    {"A) Asia", "B) África", "C) Europa"}, {"A) Febrero", "B) Todos los meses", "C) Diciembre"},
                    {"A) Oxígeno", "B) Nitrógeno", "C) Hidrógeno"}, {"A) Gabriel García Márquez", "B) Miguel de Cervantes", "C) Mario Vargas Llosa"},
                    {"A) 20", "B) 25", "C) 30"}, {"A) Tigre", "B) Elefante", "C) León"},
                    {"A) Euro", "B) Dólar", "C) Peso"}
            };

            int limite = Math.min(totalPreguntas, preguntas.length);

            for (int i = 0; i < limite; i++) {
                System.out.println("----------------------------------------");
                System.out.println("Pregunta " + (i + 1) + ":\t  " + preguntas[i]);
                System.out.println(opciones[i][0] + " \t " + opciones[i][1] + " \t  " + opciones[i][2]);
                System.out.print("Tu respuesta A    B    C: ");

                String respuesta = null;
                try {
                    int ciclos = segundosLimite * 10;
                    for (int ms = 0; ms < ciclos; ms++) {
                        if (System.in.available() > 0) {
                            respuesta = reader.readLine().trim();
                            break;
                        }
                        Thread.sleep(100);
                    }
                } catch (IOException | InterruptedException e) {
                    System.err.println("\nCuestionario interrumpido: " + e.getMessage());
                    return;
                }

                if (respuesta == null || respuesta.isEmpty()) {
                    System.out.println("\nTiempo agotado o sin respuesta registrada.\n");
                } else {
                    contestadas.incrementAndGet();
                    System.out.println("Seleccionaste: " + respuesta.toUpperCase() + "\n");
                }
            }
        };
    }

    // Método para instanciar la Lambda del Monitoreo pasando el hilo a supervisar por parámetro
    public static Runnable crearTareaMonitoreo(Thread hiloAMonitorear, AtomicInteger contestadas, int total) {
        return () -> {
            System.out.println("Monitoreo iniciado...\n");

            while (hiloAMonitorear.isAlive()) {
                try {
                    Thread.sleep(3000);
                    System.out.println("[MONITOR] Respuestas registradas hasta ahora: " + contestadas.get());
                } catch (InterruptedException e) {
                    System.err.println("Monitoreo interrumpido: " + e.getMessage());
                }
            }

            System.out.println("\nEl Cuestionario ha finalizado.");
            System.out.println("Total contestadas: \t" + contestadas.get() + " de " + total);
        };
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AtomicInteger contestadas = new AtomicInteger(0);
        int totalPreguntas = 15;
        int tiempoLimiteSeg = 5;

        System.out.println("\t J U E G O    D E     P R E G U N T A S\n");
        System.out.println("1. Empezar cuestionario");
        System.out.println("2. Salir");
        System.out.print("Opción: ");

        if (scanner.hasNextInt() && scanner.nextInt() == 1) {

            // 1. Instancia del Runnable de Preguntas pasando parámetros
            Runnable tareaPreguntas = crearTareaCuestionario(totalPreguntas, tiempoLimiteSeg, contestadas);

            // 2. Convertir en Hilo (Hilo 2)
            Thread hilo2 = new Thread(tareaPreguntas);

            // 1. Instancia del Runnable de Monitoreo pasando el hilo2 como parámetro
            Runnable tareaMonitoreo = crearTareaMonitoreo(hilo2, contestadas, totalPreguntas);

            // 2. Convertir en Hilo (Hilo 3)
            Thread hilo3 = new Thread(tareaMonitoreo);

            try {
                // 3. Iniciar el hilo del cuestionario
                hilo2.start();
                // Iniciar el monitoreo en paralelo mientras corre el cuestionario
                hilo3.start();

                // Usar join() para pausar el main hasta que ambos hilos terminen completamente
                hilo2.join();
                hilo3.join();

            } catch (InterruptedException e) {
                System.err.println("Error en la ejecución de hilos: " + e.getMessage());
            }

            System.out.println("\nPrograma finalizado exitosamente.");
        } else {
            System.out.println("Saliendo del programa...");
        }
    }
}