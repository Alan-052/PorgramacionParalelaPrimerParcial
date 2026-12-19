package ejerciciosPP.claseRunnable.hilosFiguras;

import java.util.Scanner;

public class HiloFactorial extends Thread {

    public void run() {
        System.out.println("F A C T O R I A L  \n");
        Scanner scanner = new Scanner(System.in);
        int numero=0;
        System.out.println("Ingresa un numero para calcular su factorial:\n");
        numero=scanner.nextInt();
        long resultado = 1;
        for (int i = 1; i <= numero; i++) {
            resultado *= i;
        }
        System.out.println("El factorial de " + numero + " es: " + resultado);
    }
}
