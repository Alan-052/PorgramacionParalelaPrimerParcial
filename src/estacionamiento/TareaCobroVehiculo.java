package estacionamiento;

import java.util.Scanner;

public class TareaCobroVehiculo implements Runnable {

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("SISTEMA DE COBRO DE ESTACIONAMIENTO (POR VEHÍCULO) \n");

        System.out.println("Seleccione el tipo de vehiculo:");
        System.out.println("1. Motoneta  (+$15)");
        System.out.println("2. Automovil (+$30)");
        System.out.println("3. SUV       (+$50)");
        System.out.println("4. Camion    (+$150)");
        System.out.print("Opcion: ");
        int tipoVehiculo = scanner.nextInt();

        System.out.print("Ingrese los datos en MINUTOS que estuvo el auto: ");
        int minutos = scanner.nextInt();

        System.out.print("Ingrese codigo de descuento (si no tiene, presione Enter): ");
        scanner.nextLine(); // Limpiar buffer
        String codigo = scanner.nextLine().trim();

        double totalAPagar = VehiculosCalculador.calcularTarifaConVehiculo(minutos, tipoVehiculo, codigo);

        System.out.println("\n-------------------------------------------");
        System.out.println("Tiempo registrado: " + minutos + " minutos.");
        if ("0001".equals(codigo)) {
            System.out.println("¡Descuento del 15% aplicado correctamente!");
        }
        System.out.println("Total a pagar: $ MXN \t " + totalAPagar);
        System.out.println("-------------------------------------------");

        //scanner.close();
    }
}