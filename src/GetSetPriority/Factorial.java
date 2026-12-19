package GetSetPriority;

import java.util.function.Consumer;

public class Factorial {

    // Lambda 1: Calcula el factorial de un número n
    public static Consumer<Integer> calcularFactorial = (n) -> {
        long factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        System.out.println("Factorial de " + n + " es: " + factorial);
    };

    // Lambda 2: Dibuja la pirámide y su inversa usando un ciclo
    public static Consumer<Integer> dibujarPiramide = (filas) -> {
        System.out.println("--- Pirámide ---");
        // Pirámide normal
        for (int i = 1; i <= filas; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        // Pirámide inversa
        for (int i = filas - 1; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    };
}