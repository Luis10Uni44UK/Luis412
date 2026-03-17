public class Camion extends Vehiculo {
    private int numeroEjes;

    public Camion(String placa, int numeroEjes) {
        super(placa);
        this.numeroEjes = numeroEjes;
    }

    @Override
    public int calcularPeaje() {
        return numeroEjes * 5000;
    }

    @Override
    public String toString() {
        return "Camión - Placa: " + placa + " | Ejes: " + numeroEjes + " | Peaje: $" + calcularPeaje();
    }
}

