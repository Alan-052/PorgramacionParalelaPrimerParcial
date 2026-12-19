package ejerciciosPP.claseRunnable.hilosFiguras;

import java.util.Scanner;

public class HiloCuadrado implements Runnable{

    public void run()
    {
        System.out.println(" \t A R E A  \t C U A D R A D O");
        Scanner scanner = new Scanner(System.in);
        int[] arr = new int[2];
        System.out.println("Ingresa el tamaño del lado L: "+ "\n");
        arr[0]=scanner.nextInt();
        arr[1]= arr[0]*arr[0];
        System.out.println("El resultado es: "+ arr[1]);
        System.out.println("contenido: "+ "\nLado L: " + arr[0] + "\t Resultado: "+ arr[1] );
    }
}
