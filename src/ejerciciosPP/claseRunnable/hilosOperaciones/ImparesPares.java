package ejerciciosPP.claseRunnable.hilosOperaciones;

public class ImparesPares{
    // Hilo para Pares
   public static class HiloPares implements Runnable {
        @Override
        public void run() {
            int suma = 0;
            for (int i = 0; i <= 15; i += 2) {
                System.out.println("Par: " + i);
                suma += i;
            }
            System.out.println("suma: " + suma);
        }
    }

    // Hilo para Impares
    public static class HiloImpares implements Runnable {
        @Override
        public void run() {
            int suma = 0;
            for (int i = 1; i <= 15; i += 2) {
                System.out.println("Impar: " + i);
                suma += i;
            }
            System.out.println("suma: " + suma);
        }
    }


}


