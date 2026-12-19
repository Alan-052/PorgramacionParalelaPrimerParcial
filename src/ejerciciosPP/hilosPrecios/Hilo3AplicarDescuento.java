package ejerciciosPP.hilosPrecios;
public class Hilo3AplicarDescuento extends Thread {
    private double totalCalculado;
    private double totalFinal;

    public Hilo3AplicarDescuento(double totalCalculado) {
        this.totalCalculado = totalCalculado;
    }

    @Override
    public void run() {
        System.out.println("HILO 3: Verificación y Aplicación de Descuento ");

        if (totalCalculado > 8000) {
            double descuento = totalCalculado * 0.05;
            totalFinal = totalCalculado - descuento;
            System.out.println("Aplica descuento del 5% (Monto mayor a $8000)");
            System.out.println("Descuento aplicado: $" + descuento);
        } else {
            totalFinal = totalCalculado;
            System.out.println("No aplica descuento del 5% (Monto no supera los $8000).");
        }

        System.out.println("----------------------------------------------");
        System.out.println("TOTAL FINAL A PAGAR: $" + totalFinal);
        System.out.println("----------------------------------------------");
    }
}