package ejerciciosPP.claseRunnable.hilosFiguras;

public class HiloFibonacci extends Thread {
    public void run() {
        int a = 0, b = 1;
        System.out.println("Serie Fibonacci hasta 144:");
        while (a <= 144) {
            System.out.print(a + " ");
            int siguiente = a + b;
            a = b;
            b = siguiente;
        }
        System.out.println();
    }
}
