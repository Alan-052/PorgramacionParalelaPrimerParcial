package ejerciciosPP;

import ejerciciosPP.hilosFiguras.*;
import ejerciciosPP.hilosOperaciones.*;
import ejerciciosPP.hilosPrecios.Hilo1PedirPrecios;
import ejerciciosPP.hilosPrecios.Hilo2CalcularTotal;
import ejerciciosPP.hilosPrecios.Hilo3AplicarDescuento;

public class SumaRestaApp {
    static void main() {
        SumaResta op = new SumaResta();
        //op.suma();
        //op.suma_alternativo();
        //op.resta();

        System.out.println("\n****    M   U   L   T   I   H   I   L   O   S   ****");
        HiloSuma hs = new HiloSuma();
        HiloResta hr= new HiloResta();
        HiloCirculo hiloCir = new HiloCirculo();
        HiloCuadrado hiloCua= new HiloCuadrado();
        HiloRectangulo hiloRec = new HiloRectangulo();
        HiloTriangulo hiloTr = new HiloTriangulo();
        ImparesPares hiloPar = new ImparesPares();
        HiloConteo hiloConteo= new HiloConteo();
        HiloFactorial hiloFactorial= new HiloFactorial();
        HiloFibonacci hiloFibonacci = new HiloFibonacci();

/*
        try {

            hs.start();
            hs.join();

            hr.start();
            hr.join();

            hiloCua.start();
            hiloCua.join();

            hiloCir.start();
            hiloCir.join();

            hiloRec.start();
            hiloRec.join();

            hiloTr.start();
            hiloTr.join();


        } catch (InterruptedException e) {
            System.out.println("\nEl hilo fue interrumpido: " + e.getMessage());
        }
        System.out.println("Todos los hilos han terminado de ejecutarse.");

         //Triangulo 6 s
         //Circulo 3s
         //lunes    runneable

        System.out.println("****    INICIO DE EJECUCIÓN CON MULTIHILOS    ****\n");

        ImparesPares.HiloPares hiloPares = new ImparesPares.HiloPares();
        ImparesPares.HiloImpares hiloImpares = new ImparesPares.HiloImpares();

        hiloPares.start();
        hiloImpares.start();

        try {
            hiloPares.join();
            hiloImpares.join();
        } catch (InterruptedException e) {
            System.err.println("La ejecución fue interrumpida: " + e.getMessage());
        }

        System.out.println("\n****    AMBOS HILOS HAN FINALIZADO EXITOSAMENTE    ****");
*/
        try {
            //hiloCir.start();
            //hiloCir.join();
            //hiloTr.start();
            //hiloTr.join();
            hiloCir.sleep(3000);
            hiloCir.start();
            hiloCir.join();
            hiloTr.sleep(6000);
            hiloTr.start();
            hiloTr.join();
        } catch (InterruptedException e) {
            System.err.println("La ejecución fue interrumpida: " + e.getMessage());
        }
        System.out.println("\n****    AMBOS HILOS HAN FINALIZADO EXITOSAMENTE    ****");



        try {
            hiloFibonacci.start();
            hiloFibonacci.join();
            hiloFactorial.start();
            hiloFactorial.join();
            hiloFactorial.sleep(5000);
            hiloConteo.start();
            hiloConteo.join();
        } catch (InterruptedException e) {
            System.err.println("La ejecución fue interrumpida: " + e.getMessage());
        }
        System.out.println("\n****    HILOS HAN FINALIZADO EXITOSAMENTE    ****");

        try {
            System.out.println("\n C O M P R A     3      P R O D U C T O S \n");
            Hilo1PedirPrecios hilo1 = new Hilo1PedirPrecios();
            hilo1.start();
            hilo1.join();
            Hilo2CalcularTotal hilo2 = new Hilo2CalcularTotal(hilo1.getTotalBase());
            hilo2.start();
            hilo2.join();
            Hilo3AplicarDescuento hilo3 = new Hilo3AplicarDescuento(hilo2.getTotalCalculado());
            hilo3.start();
            hilo3.join();

        } catch (InterruptedException e) {
            System.err.println("La ejecución fue interrumpida: " + e.getMessage());
        }
        System.out.println("\n****    HILOS HAN FINALIZADO EXITOSAMENTE    ****");



    }

    }
