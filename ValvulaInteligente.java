package ejercicio6;

public class ValvulaInteligente extends SistemaRiego implements Accionable, Medible {
    private String tipoCultivo;
    private int presionBar;

    public ValvulaInteligente(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion,
                              double caudalMaximo, String tipoCultivo, int presionBar) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion, caudalMaximo);
        this.tipoCultivo = tipoCultivo;
        this.presionBar = presionBar;
    }

    public String getTipoCultivo() { return tipoCultivo; }
    public int getPresionBar() { return presionBar; }

    public void setPresionBar(int presion) {
        this.presionBar = presion;
        registrarEvento("Presión ajustada a " + presion + " bar");
    }

    @Override
    public void ejecutarAccion() {
        setFuncionando(true);
        setCaudalActual(getCaudalMaximo());
        registrarEvento("Válvula abierta");
    }

    @Override
    public void detenerAccion() {
        setFuncionando(false);
        setCaudalActual(0.0);
        registrarEvento("Válvula cerrada");
    }

    @Override
    public String getEstadoAccion() {
        return isFuncionando() ? "Válvula abierta" : "Válvula cerrada";
    }

    @Override
    public double getMedicion() { return getCaudalActual(); }

    @Override
    public String getUnidadMedida() { return "L/min"; }

    @Override
    public String getTipoMedicion() { return "Caudal de agua"; }

    @Override
    public String getDetallesCompletos() {
        return super.getDetallesCompletos() + "\n" +
               " Tipo de cultivo: " + tipoCultivo + "\n" +
               " Presión: " + presionBar + " bar\n" +
               " Acción: " + getEstadoAccion();
    }
}
