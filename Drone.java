package ejercicio6;

public abstract class Drone extends Dispositivo implements Registrable {
    private double alturaVuelo;
    private double autonomiaBateria;
    private boolean enVuelo;
    private String historial;

    public Drone(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion,
                 double alturaVuelo, double autonomiaBateria) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion);
        this.alturaVuelo = alturaVuelo;
        this.autonomiaBateria = autonomiaBateria;
        this.enVuelo = false;
        this.historial = "Drone inicializado.\n";
    }

    public double getAlturaVuelo() { return alturaVuelo; }
    public void setAlturaVuelo(double altura) { this.alturaVuelo = altura; }
    public double getAutonomiaBateria() { return autonomiaBateria; }
    public boolean isEnVuelo() { return enVuelo; }

    public void despegar() {
        enVuelo = true;
        registrarEvento("Drone despegó a " + alturaVuelo + "m");
    }

    public void aterrizar() {
        enVuelo = false;
        registrarEvento("Drone aterrizó");
    }

    @Override
    public void registrarEvento(String evento) { historial += "- " + evento + "\n"; }

    @Override
    public String getHistorial() { return historial; }

    @Override
    public void limpiarHistorial() { historial = "Historial limpiado.\n"; }

    @Override
    public String getDetallesCompletos() {
        return toString() + "\n" +
               " Tipo: Drone\n" +
               " Ubicación: " + getUbicacion() + "\n" +
               " Consumo: " + getConsumoElectrico() + "W\n" +
               " Altura de vuelo: " + alturaVuelo + "m\n" +
               " Autonomía: " + autonomiaBateria + "min\n" +
               " Estado: " + (enVuelo ? "En vuelo" : "En tierra");
    }
}