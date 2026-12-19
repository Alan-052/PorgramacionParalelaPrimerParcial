package ejerciciosPP.hilosOperaciones;
import java.util.Scanner;

public class SumaResta {
    public void suma()
    {
        System.out.println(" \t S   U   M   A \t");
        Scanner scanner = new Scanner(System.in);
        int[] arr = new int[3];
        System.out.println("Ingresa un numero: "+ "\n");
        arr[0]=scanner.nextInt();
        System.out.println("Ingresa otro numero: "+ "\n");
        arr[1]=scanner.nextInt();
        arr[2]= arr[0]+arr[1];
        System.out.println("El resultado es: "+ arr[2]);
        System.out.println("contenido: "+ "\n" + arr[0] + "\t"+ arr[1]+ "\t" + arr[2] );

    }

    public void suma_alternativo()
    {
        Scanner scanner = new Scanner(System.in);
        int[] arr = new int[3];
        int r= 0;
        System.out.println("Ingresa un numero: "+ "\n");
        int a = scanner.nextInt();
        System.out.println("Ingresa otro numero: "+ "\n");
        int b = scanner.nextInt();
        r=a+b;
        System.out.println("Ingresa un numero: "+ "\n" + r);
        arr[0]=a;
        arr[1]=b;
        arr[2]=r;
        System.out.println("contenido: "+ "\n" + arr[0] + "\t"+ arr[1]+ "\t" + arr[2] );

    }

    public void resta()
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

    public void resta_alternativo()
    {
        Scanner scanner = new Scanner(System.in);
        int[] arr = new int[3];
        int r= 0;
        System.out.println("Ingresa un numero: "+ "\n");
        int a = scanner.nextInt();
        System.out.println("Ingresa otro numero: "+ "\n");
        int b = scanner.nextInt();
        r=a-b;
        System.out.println("Resultado: "+ "\t" + r);
        arr[0]=a;
        arr[1]=b;
        arr[2]=r;
        System.out.println("contenido: "+ "\n" + arr[0] + "\t"+ arr[1]+ "\t" + arr[2] );

    }

}
