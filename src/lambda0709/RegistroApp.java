package lambda0709;

import java.util.Scanner;

public class RegistroApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SISTEMA DE INSCRIPCIÓN DE ALUMNOS ===");

        // Captura del alumno
        Alumno alumno = Alumno.registrarAlumno(scanner);

        // Flujo de inscripción básica
        Inscripcion inscripcion = new Inscripcion(alumno);
        inscripcion.registrarAlumno();
        inscripcion.seleccionarMaterias(scanner);

        Cambios.mostrarMenuCambios(inscripcion, scanner);


        inscripcion.procesarInscripcion();
        Alumno.mostrarHorario(inscripcion.getAlumno(), inscripcion.getMateriasSeleccionadas());



        Cambios.mostrarMenuCambios(inscripcion, scanner);
        Alumno.mostrarHorario(inscripcion.getAlumno(), inscripcion.getMateriasSeleccionadas());

        scanner.close();
    }
}