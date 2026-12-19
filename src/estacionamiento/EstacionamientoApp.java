package estacionamiento;

public class EstacionamientoApp {
    public static void main(String[] args) {
        // Ejercicio 1 (Cobro General)
        TareaCobroEstacionamiento tarea1 = new TareaCobroEstacionamiento();
        Thread hiloCobro1 = new Thread(tarea1);

        // Ejercicio 2 (Cobro por Tipo de Vehículo)
        TareaCobroVehiculo tarea2 = new TareaCobroVehiculo();
        Thread hiloCobro2 = new Thread(tarea2);

        try {

            // Iniciar los ejercicios
            hiloCobro1.start();
            hiloCobro1.join(); // Esperar a que termine el primer hilo antes de iniciar el segundo
            hiloCobro2.start();

        } catch (InterruptedException e) {
            System.out.println("\nEl hilo fue interrumpido: " + e.getMessage());
        }
        System.out.println("Todos los hilos han terminado de ejecutarse.");
    }
}