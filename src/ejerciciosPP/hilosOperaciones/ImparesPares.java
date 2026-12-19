package ejerciciosPP.hilosOperaciones;

public class ImparesPares extends Thread{
    // Hilo para Pares
   public static class HiloPares extends Thread {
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
    public static class HiloImpares extends Thread {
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


