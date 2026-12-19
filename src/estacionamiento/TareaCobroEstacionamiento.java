package estacionamiento;
import java.util.Scanner;

public class TareaCobroEstacionamiento implements Runnable {

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println(" SISTEMA DE COBRO DE ESTACIONAMIENTO \n");

        System.out.print("Ingrese los datos en MINUTOS que estuvo el auto: ");
        int minutos = scanner.nextInt();

        System.out.print("Ingrese codigo de descuento (si no tiene, presione Enter): ");
        scanner.nextLine(); // Limpiar el buffer
        String codigo = scanner.nextLine().trim();

        double totalAPagar = CalculadorEstacionamiento.calcularTarifa(minutos, codigo); //instancia de clase

        System.out.println("\n-------------------------------------------");
        System.out.println("Tiempo registrado: " + minutos + " minutos.");
        if ("0001".equals(codigo)) {
            System.out.println("¡Descuento del 15% aplicado correctamente!");
        }
        System.out.println("Total a pagar: $ MXN \t "+ totalAPagar);
        System.out.println("-------------------------------------------");

        //scanner.close();
    }
}