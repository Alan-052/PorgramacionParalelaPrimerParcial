package ejerciciosPP.claseRunnable.hilosPreguntas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Hilo2Preguntas implements Runnable {

    private int contestadas = 0;
    private final int total = 15;

    @Override
    public void run() {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int contadorSinResponder = 0;

        System.out.println("HILO 2: Empezando cuestionario\n");
        System.out.println("(Tienes 5 segundos para responder)");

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

        for (int i = 0; i < preguntas.length; i++) {
            System.out.println("----------------------------------------\n");
            System.out.println("Pregunta " + (i + 1) + ":\t  " + preguntas[i]);
            System.out.println(opciones[i][0] + " \t " + opciones[i][1] + " \t  " + opciones[i][2]);
            System.out.print("Tu respuesta A    B    C: ");

            String respuesta = null;
            try {
                for (int ms = 0; ms < 50; ms++) {
                    if (System.in.available() > 0) {
                        respuesta = reader.readLine().trim();
                        break;
                    }
                    Thread.sleep(100);
                }
            } catch (IOException | InterruptedException e) {
                System.err.println("\nHilo 2 fue interrumpido: " + e.getMessage());
                return;
            }

            if (respuesta == null || respuesta.isEmpty()) {
                contadorSinResponder++;
                System.out.println("\nTiempo agotado o sin respuesta registrada (Omitida).\n");
            } else {
                contestadas++;
                System.out.println("Seleccionaste: " + respuesta.toUpperCase() + "\n");
            }
        }
    }

    public int getContestadas() {
        return contestadas;
    }

    public int getTotalPreguntas() {
        return total;
    }
}