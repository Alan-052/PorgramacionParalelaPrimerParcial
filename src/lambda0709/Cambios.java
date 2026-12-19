package lambda0709;

import java.util.List;
import java.util.Scanner;

public class Cambios {

    public static void mostrarMenuCambios(Inscripcion inscripcion, Scanner scanner) {
        int opcion = 0;
        while (opcion != 3) {
            System.out.println("\n=== MENÚ DE CAMBIOS EN LA INSCRIPCIÓN ===");
            System.out.println("1. Agregar materias");
            System.out.println("2. Quitar materia inscrita");
            System.out.println("3. Confirmar cambios y salir");
            System.out.print("Seleccione una opción: ");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                switch (opcion) {
                    case 1:
                        inscripcion.seleccionarMaterias(scanner);
                        break;
                    case 2:
                        quitarMateria(inscripcion, scanner);
                        break;
                    case 3:
                        System.out.println("-> Cambios guardados correctamente.");
                        break;
                    default:
                        System.out.println("-> Opción no válida.");
                }
            } else {
                System.out.println("-> Entrada inválida.");
                scanner.next();
            }
        }
    }

    private static void quitarMateria(Inscripcion inscripcion, Scanner scanner) {
        List<Materia> seleccionadas = inscripcion.getMateriasSeleccionadas();

        if (seleccionadas.isEmpty()) {
            System.out.println("\n-> No tienes materias seleccionadas para quitar.");
            return;
        }

        System.out.println("\n--- Materias actualmente seleccionadas ---");
        for (int i = 0; i < seleccionadas.size(); i++) {
            System.out.println((i + 1) + ". " + seleccionadas.get(i).getNombre() + " [" + seleccionadas.get(i).getHorario() + " hrs]");
        }

        System.out.print("Ingrese el número de la materia que desea quitar: ");
        if (scanner.hasNextInt()) {
            int indice = scanner.nextInt() - 1;
            if (indice >= 0 && indice < seleccionadas.size()) {
                Materia rem = seleccionadas.remove(indice);
                System.out.println("-> Materia '" + rem.getNombre() + "' eliminada correctamente.");
            } else {
                System.out.println("-> Número fuera de rango.");
            }
        } else {
            System.out.println("-> Entrada inválida.");
            scanner.next();
        }
    }
}