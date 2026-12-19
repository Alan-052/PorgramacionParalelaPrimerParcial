package GetSetPriority;

import java.io.IOException;

public class GetSetApp {

    public static void main(String[] args) {

        //Hilo para el Factorial con valor MAX_PRIORITY
        Thread hiloFactorial = new Thread(() -> {
            Factorial.calcularFactorial.accept(5);
        });

        hiloFactorial.setPriority(Thread.MAX_PRIORITY);

        //Hilo2 para las Pirámides con valor MIN_PRIORITY
        Thread hiloPiramide = new Thread(() -> {
            Factorial.dibujarPiramide.accept(5);
        });
        hiloPiramide.setPriority(Thread.MIN_PRIORITY);

        // ejecuciones
        try {
            System.out.println("_-_1. FACTORIAL (VALOR MÁXIMO DE PRIORIDAD) _-_");
            hiloFactorial.start();
            hiloFactorial.join(); // Esperar a que termine el factorial

            System.out.println("\n2. PIRÁMIDE E INVERSA (VALOR MÍNIMO DE PRIORIDAD)");
            hiloPiramide.start();
            hiloPiramide.join(); // Esperar a que terminen las pirámides

            //EJECUCIÓN DE APLICACIONES EN HILOS USANDO LAMBDAS


            System.out.println("\nABRIR APLICACIONES OFFICE ");

            // Hilo Bloc de Notas (Prioridad Máxima)
            Thread hiloNotepad = new Thread(() -> {
                try {
                    Runtime.getRuntime().exec("notepad.exe");
                    System.out.println("Bloc de notas abierto.");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
            hiloNotepad.setPriority(Thread.MAX_PRIORITY);

            // Hilo Word (Prioridad Media / Normal)
            Thread hiloWord = new Thread(() -> {
                try {
                    Runtime.getRuntime().exec(new String[]{"cmd.exe", "/c", "start winword"});
                    System.out.println("Word abierto.");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
            hiloWord.setPriority(Thread.NORM_PRIORITY);

            // Hilo PowerPoint (Prioridad Mínima)
            Thread hiloPowerPoint = new Thread(() -> {
                try {
                    Runtime.getRuntime().exec(new String[]{"cmd.exe", "/c", "start powerpnt"});
                    System.out.println("PowerPoint abierto.");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
            hiloPowerPoint.setPriority(Thread.MIN_PRIORITY);

            // Iniciar hilos de las aplicaciones
            hiloNotepad.start();
            hiloWord.start();
            hiloPowerPoint.start();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}