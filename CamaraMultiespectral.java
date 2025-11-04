package ejercicio6;

public class CamaraMultiespectral extends Dispositivo implements Accionable, Registrable, Medible {
    private int numeroBandas;
    private String tipoAnalisis;
    private int imagenesCapturadas;
    private boolean capturando;
    private String historial;

    public CamaraMultiespectral(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion,
                                int numeroBandas, String tipoAnalisis) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion);
        this.numeroBandas = numeroBandas;
        this.tipoAnalisis = tipoAnalisis;
        this.imagenesCapturadas = 0;
        this.capturando = false;
        this.historial = "Cámara multiespectral inicializada.\n";
    }

    public int getNumeroBandas() { return numeroBandas; }
    public String getTipoAnalisis() { return tipoAnalisis; }
    public int getImagenesCapturadas() { return imagenesCapturadas; }

    @Override
    public void ejecutarAccion() {
        capturando = true;
        imagenesCapturadas++;
        registrarEvento("Captura multiespectral #" + imagenesCapturadas + " (" + tipoAnalisis + ")");
    }

    @Override
    public void detenerAccion() {
        capturando = false;
        registrarEvento("Captura detenida");
    }

    @Override
    public String getEstadoAccion() { return capturando ? "Capturando" : "Inactiva"; }

    @Override
    public void registrarEvento(String evento) { historial += "- " + evento + "\n"; }

    @Override
    public String getHistorial() { return historial; }

    @Override
    public void limpiarHistorial() { historial = "Historial limpiado.\n"; }

    @Override
    public double getMedicion() { return numeroBandas; }

    @Override
    public String getUnidadMedida() { return "bandas"; }

    @Override
    public String getTipoMedicion() { return "Bandas espectrales"; }

    @Override
    public String getDetallesCompletos() {
        return toString() + "\n" +
               " Tipo: Cámara Multiespectral\n" +
               " Ubicación: " + getUbicacion() + "\n" +
               " Consumo: " + getConsumoElectrico() + "W\n" +
               " Número de bandas: " + numeroBandas + "\n" +
               " Tipo de análisis: " + tipoAnalisis + "\n" +
               " Imágenes capturadas: " + imagenesCapturadas + "\n" +
               " Estado: " + getEstadoAccion();
    }
}