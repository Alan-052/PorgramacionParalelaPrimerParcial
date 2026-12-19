package ejercicios_clase_1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejercicios {

    // Ejercicio 1: Dibujar Figura
    public void ejecutarFigura() {
        int filas = 5;

        System.out.println("--- FIGURA DE ASTERISCOS ---");
        for (int i = 1; i <= filas; i++) {
            for (int j = 1; j <= 9; j++) {
                if (j <= i || j >= 10 - i) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    // Ejercicio 2: Dibujar Triángulo
    public void ejecutarTriangulo() {
        int filas = 5;

        System.out.println("--- TRIÁNGULO ---");
        for (int i = 1; i <= filas; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
    }

    // Ejercicio 3: Calculadora Dinámica
    public void ejecutarCalculadora(Scanner scanner) {
        List<Double> numeros = new ArrayList<>();

        System.out.println("--- CALCULADORA DINÁMICA ---");
        System.out.println("Ingresa los números uno por uno.");
        System.out.println("Escribe cualquier letra o 'FIN' cuando hayas terminado.\n");

        int contador = 1;
        while (true) {
            System.out.print("Número " + contador + ": ");
            if (scanner.hasNextDouble()) {
                numeros.add(scanner.nextDouble());
                contador++;
            } else {
                scanner.next(); // Limpia la entrada no numérica
                break;
            }
        }

        if (numeros.isEmpty()) {
            System.out.println("No ingresaste ningún número.\n");
            return;
        }

        System.out.println("\nSe ingresaron " + numeros.size() + " números.");
        System.out.println("Selecciona la operación:");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Promedio");
        System.out.print("Opción: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Opción no válida.\n");
            return;
        }

        int opcion = scanner.nextInt();
        double resultado = numeros.get(0);

        switch (opcion) {
            case 1:
                for (int i = 1; i < numeros.size(); i++) resultado += numeros.get(i);
                System.out.println("Resultado de la suma: " + resultado);
                break;

            case 2:
                for (int i = 1; i < numeros.size(); i++) resultado -= numeros.get(i);
                System.out.println("Resultado de la resta: " + resultado);
                break;

            case 3:
                for (int i = 1; i < numeros.size(); i++) resultado *= numeros.get(i);
                System.out.println("Resultado de la multiplicación: " + resultado);
                break;

            case 4:
                double suma = 0;
                for (double num : numeros) suma += num;
                resultado = suma / numeros.size();
                System.out.println("El promedio es: " + resultado);
                break;

            default:
                System.out.println("Opción no válida.");
        }
        System.out.println();
    }
}