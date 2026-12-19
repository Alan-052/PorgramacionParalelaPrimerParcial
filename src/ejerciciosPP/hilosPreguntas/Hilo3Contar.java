package ejerciciosPP.hilosPreguntas;

public class Hilo3Contar extends Thread {

    private Hilo2Preguntas h2P;

    // Recibe la misma referencia que se ejecuta en el Main
    public Hilo3Contar(Hilo2Preguntas h2P) {
        this.h2P = h2P;
    }

    @Override
    public void run() {
        System.out.println("Monitoreo iniciado...\n");

        // Mientras el Hilo 2 esté activo
        while (h2P.isAlive()) {
            try {
                Thread.sleep(5000); // Revisa el avance cada 3 segundos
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