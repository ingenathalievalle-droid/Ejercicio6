package ejercicio6;

public class SensorHumedad extends Sensor {
    private int profundidad;

    public SensorHumedad(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion, int profundidad) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion, 0.0, 100.0);
        this.profundidad = profundidad;
        setValorActual(30.0 + Math.random() * 40.0);
    }

    public int getProfundidad() { return profundidad; }

    @Override
    public String getUnidadMedida() { return "%"; }

    @Override
    public String getTipoMedicion() { return "Humedad del suelo"; }

    @Override
    public String getDetallesCompletos() {
        return super.getDetallesCompletos() + "\n" + " Profundidad: " + profundidad + " cm";
    }
}
