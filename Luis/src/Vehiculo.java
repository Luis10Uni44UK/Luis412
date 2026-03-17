public abstract class Vehiculo {
    protected String placa;

    public Vehiculo(String placa) {
        this.placa = placa;
    }

    public abstract int calcularPeaje();

    @Override
    public String toString() {
        return "Vehículo - Placa: " + placa + " | Peaje: $" + calcularPeaje();
    }
}

