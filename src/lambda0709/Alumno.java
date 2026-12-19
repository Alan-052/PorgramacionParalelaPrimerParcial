package lambda0709;
import java.util.List;
import java.util.Scanner;

public class Alumno {
    private String nombre;
    private String matricula;

    public Alumno(String nombre, String matricula) {
        this.nombre = nombre;
        this.matricula = matricula;
    }

    public static Alumno registrarAlumno(Scanner scanner) {
        System.out.print("Ingrese la matrícula del alumno: ");
        String matricula = scanner.nextLine();

        System.out.print("Ingrese el nombre del alumno: ");
        String nombre = scanner.nextLine();

        return new Alumno(nombre, matricula);
    }


    public static void mostrarHorario(Alumno alumno, List<Materia> materias) {
        System.out.println("\n==================================================");
        System.out.println("            HORARIO GENERADO - ALUMNO             ");
        System.out.println("Matrícula: " + alumno.getMatricula());
        System.out.println("Alumno:    " + alumno.getNombre());
        System.out.println("--------------------------------------------------");
        if (materias == null || materias.isEmpty()) {
            System.out.println("No se seleccionó ninguna materia.");
        } else {
            for (Materia m : materias) {
                System.out.printf("• %-20s | Horario: %s hrs\n", m.getNombre(), m.getHorario());
            }
        }
        System.out.println("==================================================\n");
    }

    public String getNombre() {
        return nombre;
    }

    public String getMatricula() {
        return matricula;
    }
}