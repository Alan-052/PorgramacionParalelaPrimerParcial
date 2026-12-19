package ejerciciosPP.claseRunnable.hilosFiguras;

public class HiloConteo implements Runnable{
    public void run() {
        System.out.println("C   O   N   T   E   O  \n");

        System.out.println("Iniciando conteo hasta el 10:");
        for (int i = 1; i <= 10; i++) {
            System.out.println("Número: " + i);
            try {
                Thread.sleep(3000); // Pausa de 3 segundos por cada conteo
            } catch (InterruptedException e) {
                System.err.println("El conteo fue interrumpido: " + e.getMessage());
                Thread.currentThread().interrupt();
            }
        }

    }
}
