package ejercicio6;

public abstract class SistemaRiego extends Dispositivo implements Registrable {
    private double caudalMaximo;
    private double caudalActual;
    private boolean funcionando;
    private String historial;

    public SistemaRiego(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion, double caudalMaximo) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion);
        this.caudalMaximo = caudalMaximo;
        this.caudalActual = 0.0;
        this.funcionando = false;
        this.historial = "Sistema de riego inicializado.\n";
    }

    public double getCaudalMaximo() { return caudalMaximo; }
    public double getCaudalActual() { return caudalActual; }

    public void setCaudalActual(double caudal) {
        this.caudalActual = caudal;
        registrarEvento("Caudal ajustado a " + caudal + " L/min");
    }

    public boolean isFuncionando() { return funcionando; }
    protected void setFuncionando(boolean estado) { this.funcionando = estado; }

    @Override
    public void registrarEvento(String evento) { historial += "- " + evento + "\n"; }

    @Override
    public String getHistorial() { return historial; }

    @Override
    public void limpiarHistorial() { historial = "Historial limpiado.\n"; }

    @Override
    public String getDetallesCompletos() {
        return toString() + "\n" +
                " Tipo: Sistema de Riego\n" +
                " Ubicación: " + getUbicacion() + "\n" +
                " Consumo: " + getConsumoElectrico() + "W\n" +
                " Caudal máximo: " + caudalMaximo + " L/min\n" +
                " Caudal actual: " + caudalActual + " L/min\n" +
                " Estado: " + (funcionando ? "Funcionando" : "Detenido");
    }
}