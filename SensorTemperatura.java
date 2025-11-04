package ejercicio6;

public class SensorTemperatura extends Sensor {
    private boolean incluyeRadiacion;

    public SensorTemperatura(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion, boolean incluyeRadiacion) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion, -10.0, 50.0);
        this.incluyeRadiacion = incluyeRadiacion;
        setValorActual(18.0 + Math.random() * 12.0);
    }

    public boolean isIncluyeRadiacion() { return incluyeRadiacion; }

    @Override
    public String getUnidadMedida() { return "°C"; }

    @Override
    public String getTipoMedicion() { return "Temperatura ambiente"; }

    @Override
    public String getDetallesCompletos() {
        return super.getDetallesCompletos() + "\n" + " Incluye medición de radiación: " + (incluyeRadiacion ? "Sí" : "No");
    }
}
