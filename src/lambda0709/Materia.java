package lambda0709;
import java.util.ArrayList;
import java.util.List;

public class Materia {
    private int id;
    private String nombre;
    private String horario; // Formato 24hrs

    public Materia(int id, String nombre, String horario) {
        this.id = id;
        this.nombre = nombre;
        this.horario = horario;
    }

    public static List<Materia> obtenerCatalogo() {
        List<Materia> catalogo = new ArrayList<>();
        catalogo.add(new Materia(1, "BD", "07:00 - 09:00"));
        catalogo.add(new Materia(2, "Redes", "09:00 - 11:00"));
        catalogo.add(new Materia(3, "POO", "11:00 - 13:00"));
        catalogo.add(new Materia(4, "Paralela", "13:00 - 15:00"));
        catalogo.add(new Materia(5, "Estructura de Datos", "15:00 - 17:00"));
        return catalogo;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getHorario() {
        return horario;
    }

    @Override
    public String toString() {
        return id + ". " + nombre + " [" + horario + " hrs]";
    }
}