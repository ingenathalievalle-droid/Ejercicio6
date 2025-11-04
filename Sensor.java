package ejercicio6;

public abstract class Sensor extends Dispositivo implements Medible, Registrable {
    private double valorActual;
    private double valorMinimo;
    private double valorMaximo;
    private String historial;

    public Sensor(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion,
                  double valorMinimo, double valorMaximo) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion);
        this.valorMinimo = valorMinimo;
        this.valorMaximo = valorMaximo;
        this.valorActual = (valorMinimo + valorMaximo) / 2.0;
        this.historial = "Sensor inicializado.\n";
    }

    public double getValorActual() { return valorActual; }
    public void setValorActual(double valor) {
        this.valorActual = valor;
        registrarEvento("Medición actualizada a " + valor);
    }
    public double getValorMinimo() { return valorMinimo; }
    public double getValorMaximo() { return valorMaximo; }

    @Override
    public double getMedicion() { return valorActual; }

    @Override
    public void registrarEvento(String evento) { historial += "- " + evento + "\n"; }

    @Override
    public String getHistorial() { return historial; }

    @Override
    public void limpiarHistorial() { historial = "Historial limpiado.\n"; }

    @Override
    public String getDetallesCompletos() {
        return toString() + "\n" +
               " Tipo: Sensor - " + getTipoMedicion() + "\n" +
               " Ubicación: " + getUbicacion() + "\n" +
               " Consumo: " + getConsumoElectrico() + "W\n" +
               " Medición actual: " + getMedicion() + " " + getUnidadMedida() + "\n" +
               " Rango: " + valorMinimo + " - " + valorMaximo + " " + getUnidadMedida();
    }
}
