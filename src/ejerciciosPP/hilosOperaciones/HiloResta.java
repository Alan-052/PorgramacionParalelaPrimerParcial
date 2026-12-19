package ejerciciosPP.hilosOperaciones;

import java.util.Scanner;

public class HiloResta extends Thread{
    public void run()
    {
        System.out.println(" \t R   E   S   T   A \t");
        Scanner scanner = new Scanner(System.in);
        int[] arr = new int[3];
        System.out.println("Ingresa un numero: "+ "\n");
        arr[0]=scanner.nextInt();
        System.out.println("Ingresa otro numero: "+ "\n");
        arr[1]=scanner.nextInt();
        arr[2]= arr[0]-arr[1];
        System.out.println("El resultado es: "+ arr[2]);
        System.out.println("contenido: "+ "\n" + arr[0] + "\t"+ arr[1]+ "\t" + arr[2] );
    }
}
