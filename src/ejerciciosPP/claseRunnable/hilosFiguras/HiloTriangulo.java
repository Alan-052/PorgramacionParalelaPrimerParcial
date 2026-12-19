package ejerciciosPP.claseRunnable.hilosFiguras;

import java.util.Scanner;

public class HiloTriangulo implements Runnable{
    public void run()
    {
        System.out.println(" \t A R E A  \t T R I A N G U L O");
        Scanner scanner = new Scanner(System.in);
        int[] arr = new int[3];
        System.out.println("Ingresa el tamaño de la base: "+ "\n");
        arr[0]=scanner.nextInt();
        System.out.println("Ingresa el tamaño de la altura: "+ "\n");
        arr[1]=scanner.nextInt();
        arr[2]= (arr[0]*arr[1])/2;
        System.out.println("El resultado es: "+ arr[2]);
        System.out.println("contenido: "+ "\n" + arr[0] + "\t"+ arr[1]+ "\t" + arr[2] );
    }
}
