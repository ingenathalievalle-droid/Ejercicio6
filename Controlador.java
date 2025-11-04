package ejercicio6;

import java.util.ArrayList;

public class Controlador {
    private Catalogo modelo;
    private Vista vista;

    public Controlador(Catalogo modelo, Vista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void iniciar() {
        boolean continuar = true;
        while (continuar) {
            vista.mostrarMenuPrincipal();
            int opcion = vista.leerOpcion();
            if (opcion == 1) {
                listarTodosLosDispositivos();
            } else if (opcion == 2) {
                buscarDispositivoPorId();
            } else if (opcion == 3) {
                buscarDispositivoPorNombre();
            } else if (opcion == 4) {
                ordenarPorConsumoElectrico();
            } else if (opcion == 5) {
                vista.mostrarMensaje("¡Gracias por usar el sistema! Hasta pronto.");
                continuar = false;
            } else {
                vista.mostrarError("Opción inválida. Por favor ingrese un número del 1 al 5.");
            }
        }
        vista.cerrar();
    }

    public void listarTodosLosDispositivos() {
        ArrayList<Dispositivo> dispositivos = modelo.getDispositivos();
        vista.mostrarDispositivos(dispositivos);
        if (!dispositivos.isEmpty()) {
            vista.mostrarMensaje("ℹ Para ver detalles completos de un dispositivo, use la opción 2 (Buscar por ID).");
        }
    }

    public void buscarDispositivoPorId() {
        vista.mostrarMensaje("Ingrese el ID del dispositivo:");
        String id = vista.leerTexto();
        if (id.isEmpty()) {
            vista.mostrarError("El ID no puede estar vacío.");
            return;
        }
        Dispositivo dispositivo = modelo.buscarPorId(id);
        vista.mostrarDispositivo(dispositivo);
    }

    public void buscarDispositivoPorNombre() {
        vista.mostrarMensaje("Ingrese el nombre o parte del nombre del dispositivo:");
        String nombre = vista.leerTexto();
        if (nombre.isEmpty()) {
            vista.mostrarError("El nombre no puede estar vacío.");
            return;
        }
        ArrayList<Dispositivo> resultados = modelo.buscarPorNombre(nombre);
        if (resultados.isEmpty()) {
            vista.mostrarMensaje("No se encontraron dispositivos con el nombre: " + nombre);
        } else {
            vista.mostrarMensaje("Se encontraron " + resultados.size() + " dispositivo(s) que coinciden con: " + nombre);
            vista.mostrarDispositivos(resultados);
        }
    }

    public void ordenarPorConsumoElectrico() {
        modelo.ordenarPorConsumo();
        vista.mostrarMensaje("✓ Dispositivos ordenados por consumo eléctrico (menor a mayor):");
        ArrayList<Dispositivo> dispositivos = modelo.getDispositivos();
        vista.mostrarDispositivos(dispositivos);
        if (!dispositivos.isEmpty()) {
            double consumoTotal = 0;
            for (Dispositivo d : dispositivos) {
                consumoTotal += d.getConsumoElectrico();
            }
            vista.mostrarMensaje(String.format("📊 Consumo total de la finca: %.1f W", consumoTotal));
        }
    }
}