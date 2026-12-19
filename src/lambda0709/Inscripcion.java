package lambda0709;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Inscripcion {
    private Alumno alumno;
    private List<Materia> materiasDisponibles;
    private List<Materia> materiasSeleccionadas;

    public Inscripcion(Alumno alumno) {
        this.alumno = alumno;
        this.materiasSeleccionadas = new ArrayList<>();
        this.materiasDisponibles = Materia.obtenerCatalogo();
    }

    public void registrarAlumno() {
        System.out.println("\n[REGISTRO] Alumno cargado en el sistema:");
        System.out.println("Matrícula: " + alumno.getMatricula() + " | Nombre: " + alumno.getNombre());
    }

    public void mostrarMaterias() {
        System.out.println("\n--- Materias Disponibles ---");
        for (Materia m : materiasDisponibles) {
            System.out.println(m);
        }
        System.out.println("6. TERMINAR");
    }

    public void seleccionarMaterias(Scanner scanner) {
        int opcion = 0;
        while (opcion != 6) {
            mostrarMaterias();
            System.out.print("Selecciona una opción (1-6): ");
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                if (opcion >= 1 && opcion <= 5) {
                    Materia seleccionada = materiasDisponibles.get(opcion - 1);
                    if (!materiasSeleccionadas.contains(seleccionada)) {
                        materiasSeleccionadas.add(seleccionada);
                        System.out.println("-> Materia agregada: " + seleccionada.getNombre());
                    } else {
                        System.out.println("-> Ya has seleccionado esta materia previamente.");
                    }
                } else if (opcion == 6) {
                    System.out.println("-> Finalizando selección de materias...");
                } else {
                    System.out.println("-> Opción no válida.");
                }
            } else {
                System.out.println("-> Entrada inválida.");
                scanner.next();
            }
        }
    }

    public void procesarInscripcion() {
        System.out.println("\n--- SIMULACIÓN DEL PROCESO DE INSCRIPCIÓN (MULTIHILO / LAMBDAS) ---");

        // Hilo 1: Valida Materias
        Thread hilo1 = new Thread(() -> {
            try {
                System.out.println("[Hilo 1] Validando materias seleccionadas...");
                Thread.sleep(1000);
                System.out.println("[Hilo 1] Materias validadas exitosamente (" + materiasSeleccionadas.size() + " materias).");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Hilo 2: Valida Horarios
        Thread hilo2 = new Thread(() -> {
            try {
                System.out.println("[Hilo 2] Validando traslape de horarios (Formato 24hrs)...");
                Thread.sleep(1000);
                System.out.println("[Hilo 2] Horarios validados sin traslapes.");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Hilo 3: Genera Horario
        Thread hilo3 = new Thread(() -> {
            try {
                System.out.println("[Hilo 3] Generando simulación de carga académica...");
                Thread.sleep(1000);
                System.out.println("[Hilo 3] Horario generado exitosamente.");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Ejecución ordenada usando join()
        try {
            hilo1.start();
            hilo1.join();

            hilo2.start();
            hilo2.join();

            hilo3.start();
            hilo3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

//getter
    public List<Materia> getMateriasSeleccionadas() {
        return materiasSeleccionadas;
    }

    public Alumno getAlumno() {
        return alumno;
    }
}