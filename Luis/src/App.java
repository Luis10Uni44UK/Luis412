public class App {
    public static void main(String[] args) {
        // Crear estación de peaje
        Peaje peajeSur = new Peaje("Peaje Sur", "Valle del Cauca");

        // Añadir vehículos
        peajeSur.añadirVehiculo(new Carro("ABC123"));
        peajeSur.añadirVehiculo(new Camion("GHI789", 2));
        peajeSur.añadirVehiculo(new Carro("DEF456"));
        peajeSur.añadirVehiculo(new Camion("JKL012", 3));

        // Mostrar reporte
        peajeSur.imprimirReporte();
    }
}

