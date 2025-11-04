package ejercicio6;

public abstract class Dispositivo implements Comparable<Dispositivo> {
    private String id;
    private String nombre;
    private String fabricante;
    private double consumoElectrico;
    private String ubicacion;
    private boolean activo;

    public Dispositivo(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion) {
        this.id = id;
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.consumoElectrico = consumoElectrico;
        this.ubicacion = ubicacion;
        this.activo = true;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getFabricante() { return fabricante; }
    public double getConsumoElectrico() { return consumoElectrico; }
    public String getUbicacion() { return ubicacion; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    @Override
    public int compareTo(Dispositivo otro) {
        return Double.compare(this.consumoElectrico, otro.consumoElectrico);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%.1fW)", id, nombre, fabricante, consumoElectrico);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Dispositivo otro = (Dispositivo) obj;
        return id.equals(otro.id);
    }

    public abstract String getDetallesCompletos();
}
