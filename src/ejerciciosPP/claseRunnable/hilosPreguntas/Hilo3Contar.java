package ejerciciosPP.claseRunnable.hilosPreguntas;

public class Hilo3Contar implements Runnable {

    private Hilo2Preguntas h2P;
    private Thread hilo2Thread; // Referencia al wrapper Thread

    // Recibes la lógica (h2P) y el hilo que la ejecuta (hilo2Thread)
    public Hilo3Contar(Hilo2Preguntas h2P, Thread hilo2Thread) {
        this.h2P = h2P;
        this.hilo2Thread = hilo2Thread;
    }

    @Override
    public void run() {
        System.out.println("Monitoreo iniciado...\n");

        // El método isAlive() se evalúa sobre el objeto Thread
        while (hilo2Thread.isAlive()) {
            try {
                Thread.sleep(5000); // Revisa el avance cada 5 segundos
                System.out.println("Respuestas registradas hasta ahora: "
                        + h2P.getContestadas());
            } catch (InterruptedException e) {
                System.err.println("Hilo 3 interrumpido: " + e.getMessage());
            }
        }

        // Reporte final una vez que Hilo 2 termina
        System.out.println("\nEl Hilo 2 ha terminado.");
        System.out.println("total contestadas: \t"
                + h2P.getContestadas() + " de " + h2P.getTotalPreguntas());
    }
}