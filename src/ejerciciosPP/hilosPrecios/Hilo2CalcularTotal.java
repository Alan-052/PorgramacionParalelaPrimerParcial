package ejerciciosPP.hilosPrecios;

public class Hilo2CalcularTotal extends Thread {
    private double totalBase;
    private double totalCalculado;

    public Hilo2CalcularTotal(double totalBase) {
        this.totalBase = totalBase;
    }

    @Override
    public void run() {
        System.out.println("HILO 2: Calculando Total\n");
        System.out.println("espera durante 8 segundos...");

        try {
            Thread.sleep(8000);
        } catch (InterruptedException e) {
            System.err.println("Hilo 2 fue interrumpido: " + e.getMessage());
        }

        totalCalculado = totalBase;
        System.out.println("Hilo 2 finalizado: El total base a pagar es $" + totalCalculado + "\n");
    }

    public double getTotalCalculado() {
        return totalCalculado;
    }
}