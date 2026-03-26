public class Automovil extends Vehiculo {
    private int numeroPuertas;
    private String tipoTransmision;
    private int capacidadPasajeros;

    public Automovil(String placa, String marca, String modelo, int anio, double costoPorDia,
                     int numeroPuertas, String tipoTransmision, int capacidadPasajeros) {
        super(placa, marca, modelo, anio, costoPorDia);
        this.numeroPuertas = numeroPuertas;
        this.tipoTransmision = tipoTransmision;
        this.capacidadPasajeros = capacidadPasajeros;
    }
}