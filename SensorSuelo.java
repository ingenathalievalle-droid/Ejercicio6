package ejercicio6;

public class SensorSuelo extends Sensor {
    private String tipoSuelo;

    public SensorSuelo(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion, String tipoSuelo) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion, 0.0, 14.0);
        this.tipoSuelo = tipoSuelo;
        setValorActual(6.5 + Math.random() * 2.0);
    }

    public String getTipoSuelo() { return tipoSuelo; }

    @Override
    public String getUnidadMedida() { return "pH"; }

    @Override
    public String getTipoMedicion() { return "pH del suelo"; }

    @Override
    public String getDetallesCompletos() {
        return super.getDetallesCompletos() + "\n" + " Tipo de suelo: " + tipoSuelo;
    }
}
