package estacionamiento;

public class CalculadorEstacionamiento {

    public static double calcularTarifa(int minutos, String codigoDescuento) {
        if (minutos <= 15) {
            return 0.0; // Los primeros 15 minutos son gratis
        }

        double total = 0.0;

        if (minutos >= 1440) { // Más de 24 horas (1440 minutos)
            int dias = (int) Math.ceil((double) minutos / 1440);
            total = dias * 2000.0;
        } else if (minutos >= 360) { // Más de 6 horas (360 minutos) hasta 24 horas
            total = 1000.0;
        } else if (minutos <= 60) { // 1ra hora (de 16 a 60 minutos)
            total = 100.0;
        } else if (minutos <= 120) { // 2da hora (de 61 a 120 minutos)
            total = 200.0;
        } else { // De la 3ra a la 6ta hora (de 121 a 360 minutos)
        total =  450.0;
    }

        // Aplicar el 15% de descuento si el código es 0001
        if ("0001".equals(codigoDescuento)) {
            total = total * 0.85;
        }

        return total;
    }
}