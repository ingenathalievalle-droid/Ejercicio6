package ejercicio6;

public class DroneRiego extends Drone implements Accionable {
    private double capacidadTanque;
    private double nivelAgua;
    private boolean rociando;

    public DroneRiego(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion,
                      double alturaVuelo, double autonomiaBateria, double capacidadTanque) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion, alturaVuelo, autonomiaBateria);
        this.capacidadTanque = capacidadTanque;
        this.nivelAgua = capacidadTanque;
        this.rociando = false;
    }

    public double getCapacidadTanque() { return capacidadTanque; }
    public double getNivelAgua() { return nivelAgua; }
    public void setNivelAgua(double nivel) { this.nivelAgua = nivel; }

    public void recargarAgua() {
        nivelAgua = capacidadTanque;
        registrarEvento("Tanque recargado");
    }

    @Override
    public void ejecutarAccion() {
        if (nivelAgua > 0 && isEnVuelo()) {
            rociando = true;
            registrarEvento("Iniciando riego aéreo");
        }
    }

    @Override
    public void detenerAccion() {
        rociando = false;
        registrarEvento("Riego detenido");
    }

    @Override
    public String getEstadoAccion() { return rociando ? "Rociando agua" : "Inactivo"; }

    @Override
    public String getDetallesCompletos() {
        return super.getDetallesCompletos() + "\n" +
               " Capacidad tanque: " + capacidadTanque + "L\n" +
               " Nivel de agua: " + nivelAgua + "L\n" +
               " Acción: " + getEstadoAccion();
    }
}
