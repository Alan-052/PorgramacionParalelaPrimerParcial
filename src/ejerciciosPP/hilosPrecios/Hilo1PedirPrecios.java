package ejerciciosPP.hilosPrecios;

import java.util.Scanner;

public class Hilo1PedirPrecios extends Thread {
    private double precioLaptop;
    private double precioCelular;
    private double precioCargador;
    private double totalBase;

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("HILO 1: Captura de Precios");

        System.out.print("Ingrese el precio de la Laptop: $");
        precioLaptop = scanner.nextDouble();

        System.out.print("Ingrese el precio del Celular: $");
        precioCelular = scanner.nextDouble();

        System.out.print("Ingrese el precio del Cargador: $");
        precioCargador = scanner.nextDouble();

        totalBase = precioLaptop + precioCelular + precioCargador;
        System.out.println("Hilo 1 finalizado: Precios capturados correctamente.\n");
    }

    public double getTotalBase() {
        return totalBase;
    }
}