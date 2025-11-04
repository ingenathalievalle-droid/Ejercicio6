package ejercicio6;

public class AspersorAutomatico extends SistemaRiego implements Accionable {
    private double radioCobertura;
    private int numeroAspersores;

    public AspersorAutomatico(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion,
                              double caudalMaximo, double radioCobertura, int numeroAspersores) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion, caudalMaximo);
        this.radioCobertura = radioCobertura;
        this.numeroAspersores = numeroAspersores;
    }

    public double getRadioCobertura() { return radioCobertura; }
    public int getNumeroAspersores() { return numeroAspersores; }

    @Override
    public void ejecutarAccion() {
        setFuncionando(true);
        setCaudalActual(getCaudalMaximo());
        registrarEvento("Aspersores activados");
    }

    @Override
    public void detenerAccion() {
        setFuncionando(false);
        setCaudalActual(0.0);
        registrarEvento("Aspersores desactivados");
    }

    @Override
    public String getEstadoAccion() {
        return isFuncionando() ? "Aspersores activos" : "Aspersores inactivos";
    }

    @Override
    public String getDetallesCompletos() {
        return super.getDetallesCompletos() + "\n" +
               " Radio de cobertura: " + radioCobertura + "m\n" +
               " Número de aspersores: " + numeroAspersores + "\n" +
               " Acción: " + getEstadoAccion();
    }
}
