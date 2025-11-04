package ejercicio6;

public class EstacionMeteorologica extends Dispositivo implements Medible, Registrable {
    private double temperatura;
    private double humedad;
    private double presion;
    private double velocidadViento;
    private String historial;

    public EstacionMeteorologica(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion);
        this.temperatura = 20.0 + Math.random() * 10.0;
        this.humedad = 50.0 + Math.random() * 30.0;
        this.presion = 1010.0 + Math.random() * 20.0;
        this.velocidadViento = Math.random() * 15.0;
        this.historial = "Estacion meteorologica inicializada.\n";
    }

    public double getTemperatura() { return temperatura; }
    public void setTemperatura(double temp) {
        this.temperatura = temp;
        registrarEvento("Temperatura: " + temp + " grados C");
    }

    public double getHumedad() { return humedad; }
    public void setHumedad(double hum) {
        this.humedad = hum;
        registrarEvento("Humedad: " + hum + "%");
    }

    public double getPresion() { return presion; }
    public void setPresion(double pres) {
        this.presion = pres;
        registrarEvento("Presion: " + pres + " hPa");
    }

    public double getVelocidadViento() { return velocidadViento; }
    public void setVelocidadViento(double vel) {
        this.velocidadViento = vel;
        registrarEvento("Viento: " + vel + " km/h");
    }

    @Override
    public double getMedicion() { return temperatura; }

    @Override
    public String getUnidadMedida() { return "grados C"; }

    @Override
    public String getTipoMedicion() { return "Temperatura (principal)"; }

    @Override
    public void registrarEvento(String evento) { historial += "- " + evento + "\n"; }

    @Override
    public String getHistorial() { return historial; }

    @Override
    public void limpiarHistorial() { historial = "Historial limpiado.\n"; }

    @Override
    public String getDetallesCompletos() {
        return toString() + "\n" +
               " Tipo: Estacion Meteorologica\n" +
               " Ubicacion: " + getUbicacion() + "\n" +
               " Consumo: " + getConsumoElectrico() + "W\n" +
               String.format(" Temperatura: %.1f grados C\n", temperatura) +
               String.format(" Humedad: %.1f%%\n", humedad) +
               String.format(" Presion: %.1f hPa\n", presion) +
               String.format(" Velocidad del viento: %.1f km/h", velocidadViento);
    }
}
