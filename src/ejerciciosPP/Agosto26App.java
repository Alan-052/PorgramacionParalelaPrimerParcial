package ejerciciosPP;

import ejerciciosPP.claseRunnable.Suma;
import ejerciciosPP.claseRunnable.SumaT;
import ejerciciosPP.claseRunnable.hilosFiguras.*;
import ejerciciosPP.claseRunnable.hilosOperaciones.*;
import ejerciciosPP.claseRunnable.hilosPreguntas.*;



public class Agosto26App {
    static void main() {

        //Apunte
        Suma resultado = new Suma();
        Thread hilo = new Thread(resultado);
        hilo.start();
        SumaT resultadoT = new SumaT();
        resultadoT.start();

        //Hilos ParesImpares

        ImparesPares.HiloPares hiloPares = new ImparesPares.HiloPares();
        ImparesPares.HiloImpares hiloImpares = new ImparesPares.HiloImpares();

        Thread hiloP = new Thread(hiloPares);
        Thread hiloI = new Thread(hiloImpares);

        //Runnable Figuras
        HiloCirculo hiloCir = new HiloCirculo();
        HiloCuadrado hiloCua= new HiloCuadrado();
        HiloRectangulo hiloRec = new HiloRectangulo();
        HiloTriangulo hiloTr = new HiloTriangulo();

        Thread hiloCirT= new Thread(hiloCir);
        Thread hiloCuaT= new Thread(hiloCua);
        Thread hiloRecT= new Thread(hiloRec);
        Thread hiloTrT= new Thread(hiloTr);

        //Hilos Preguntas

        try {
            //Hilos impares y pares
            hiloP.start();
            hiloI.start();
            hiloP.join();
            hiloI.join();

            //Hilos figuras
            hiloCuaT.start();
            hiloCuaT.join();
            System.out.println("\n");
            hiloCirT.start();
            hiloCirT.join();
            System.out.println("\n");
            hiloRecT.start();
            hiloRecT.join();
            System.out.println("\n");
            hiloTrT.start();
            hiloTrT.join();
            System.out.println("\n");
            //hilos preguntas

            System.out.println("\t J U E G O    D E     P R E G U N T A S\n");
            Hilo1MenuInicio menu = new Hilo1MenuInicio();
            Thread menuT = new Thread(menu);
            menuT.start();


        } catch (InterruptedException e) {
            System.out.println("\nEl hilo fue interrumpido: " + e.getMessage());
        }
        System.out.println("Todos los hilos han terminado de ejecutarse.");

    }
}
