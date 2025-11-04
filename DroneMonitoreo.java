package ejercicio6;

public class DroneMonitoreo extends Drone implements Accionable, Medible {
    private int resolucionCamara;
    private int numeroImagenes;
    private boolean capturando;

    public DroneMonitoreo(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion,
                          double alturaVuelo, double autonomiaBateria, int resolucionCamara) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion, alturaVuelo, autonomiaBateria);
        this.resolucionCamara = resolucionCamara;
        this.numeroImagenes = 0;
        this.capturando = false;
    }

    public int getResolucionCamara() { return resolucionCamara; }
    public int getNumeroImagenes() { return numeroImagenes; }

    public void capturarImagen() {
        if (isEnVuelo()) {
            numeroImagenes++;
            registrarEvento("Imagen capturada (#" + numeroImagenes + ")");
        }
    }

    @Override
    public void ejecutarAccion() {
        if (isEnVuelo()) {
            capturando = true;
            capturarImagen();
        }
    }

    @Override
    public void detenerAccion() {
        capturando = false;
        registrarEvento("Captura detenida");
    }

    @Override
    public String getEstadoAccion() { return capturando ? "Capturando imágenes" : "Inactivo"; }

    @Override
    public double getMedicion() { return numeroImagenes; }

    @Override
    public String getUnidadMedida() { return "imágenes"; }

    @Override
    public String getTipoMedicion() { return "Conteo de imágenes"; }

    @Override
    public String getDetallesCompletos() {
        return super.getDetallesCompletos() + "\n" +
               " Resolución cámara: " + resolucionCamara + "MP\n" +
               " Imágenes capturadas: " + numeroImagenes + "\n" +
               " Acción: " + getEstadoAccion();
    }
}