package ejercicios_clase_1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Ejercicios ejercicios = new Ejercicios();

        ejercicios.ejecutarFigura();
        ejercicios.ejecutarTriangulo();
        ejercicios.ejecutarCalculadora(scanner);

        scanner.close();
    }
}
