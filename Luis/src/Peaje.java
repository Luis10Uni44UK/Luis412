import java.util.ArrayList;
import java.util.List;


class Peaje {
    private String nombre;
    private String departamento;
    private List<Vehiculo> vehiculosAtendidos;

    public Peaje(String nombre, String departamento) {
        this.nombre = nombre;
        this.departamento = departamento;
        this.vehiculosAtendidos = new ArrayList<>();
    }

    public void añadirVehiculo(Vehiculo vehiculo) {
        vehiculosAtendidos.add(vehiculo);
    }

    public void imprimirReporte() {
        System.out.println("\n=== REPORTE PEAJE " + nombre + " - " + departamento + " ===");
        
        int total = 0;
        
        for (Vehiculo vehi : vehiculosAtendidos) {
            System.out.println(vehi);
            total += vehi.calcularPeaje();
        }
        
        System.out.println("Total: $" + total);
    }
}


