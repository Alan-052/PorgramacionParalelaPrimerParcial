package estacionamiento;

public class VehiculosCalculador {

    public static double calcularTarifaConVehiculo(int minutos, int tipoVehiculo, String codigoDescuento) {
        if (minutos <= 15) {
            return 0.0; // Los primeros 15 minutos son gratis
        }

        double tarifaBase = 0.0;

        // 1. Cálculo base por tiempo
        if (minutos >= 1440) {
            int dias = (int) Math.ceil((double) minutos / 1440);
            tarifaBase = dias * 2000.0;
        } else if (minutos >= 360) {
            tarifaBase = 1000.0;
        } else if (minutos <= 60) {
            tarifaBase = 100.0;
        } else if (minutos <= 120) {
            tarifaBase = 200.0;
        } else {
            tarifaBase = 450.0;
        }

        // 2. Extra según tipo de vehículo (se pide antes)
        double extraVehiculo = 0.0;
        switch (tipoVehiculo) {
            case 1: // Motoneta
                extraVehiculo = 15.0;
                break;
            case 2: // Automóvil
                extraVehiculo = 30.0;
                break;
            case 3: // SUV / SUB
                extraVehiculo = 50.0;
                break;
            case 4: // Camión
                extraVehiculo = 150.0;
                break;
            default:
                extraVehiculo = 0.0;
                break;
        }

        // Subtotal antes del descuento
        double subtotal = tarifaBase + extraVehiculo;

        // 3. Aplicar descuento del 15% al final sobre el subtotal
        if ("0001".equals(codigoDescuento)) {
            subtotal = subtotal * 0.85;
        }

        return subtotal;
    }
}