package ejerciciosPP;

import ejerciciosPP.hilosPreguntas.Hilo1MenuInicio;
import ejerciciosPP.hilosPreguntas.Hilo2Preguntas;
import ejerciciosPP.hilosPreguntas.Hilo3Contar;

public class PreguntasApp {
    static void main() {
        System.out.println("\t J U E G O    D E     P R E G U N T A S\n");
        Hilo1MenuInicio menu = new Hilo1MenuInicio();
        menu.start();
    }
}
