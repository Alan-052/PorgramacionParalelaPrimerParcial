package ejerciciosPP.claseRunnable.hilosFiguras;

import java.util.Scanner;

public class HiloCirculo implements Runnable{
    public void run()
    {
        System.out.println(" \t A R E A  \t C I R C U L O");
        Scanner scanner = new Scanner(System.in);
        double[] arr = new double[2];
        System.out.println("Ingresa el tamaño del radio: "+ "\n");
        arr[0]=scanner.nextInt();
        arr[1]= 3.1416 * (arr[0]*arr[0]);
        System.out.println("El resultado es: "+ arr[1]);
        System.out.println("contenido: "+ "\n" + arr[0] + "\t"+ arr[1]+ "\t" );
    }
}
