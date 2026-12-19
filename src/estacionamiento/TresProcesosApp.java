package estacionamiento;

import java.io.IOException;

public class TresProcesosApp {
    static void main() {

        /*
        Runtime runtime = Runtime.getRuntime();

        try {
            // Abrir cada aplicación por su comando ejecutable
            runtime.exec("notepad.exe");
            runtime.exec("winword.exe");
            runtime.exec("powerpnt.exe");


            System.out.println("Abriendo aplicaciones...");

            // 1. Abrir Bloc de Notas
            ProcessBuilder pbNotepad = new ProcessBuilder("notepad.exe");
            pbNotepad.start();

            // 2. Abrir Microsoft Word
            ProcessBuilder pbWord = new ProcessBuilder("winword.exe");
            pbWord.start();

            // 3. Abrir Microsoft PowerPoint
            ProcessBuilder pbPowerPoint = new ProcessBuilder("powerpnt.exe");
            pbPowerPoint.start();

            System.out.println("¡Procesos lanzados correctamente!");

            System.out.println("Los 3 procesos fueron ejecutados.");
        } catch (IOException e) {
            e.printStackTrace();
        }*/

        try {
            System.out.println("Abriendo aplicaciones...");

            // 1. Abrir Bloc de Notas
            Runtime.getRuntime().exec("notepad.exe");

            // 2. Abrir Microsoft Word mediante cmd
            Runtime.getRuntime().exec(new String[]{"cmd.exe", "/c", "start winword"});

            // 3. Abrir Microsoft PowerPoint mediante cmd
            Runtime.getRuntime().exec(new String[]{"cmd.exe", "/c", "start powerpnt"});

            System.out.println("Los 3 procesos fueron ejecutados correctamente");
        } catch (IOException e) {
            e.printStackTrace();
        }


    }

}
