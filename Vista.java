package ejercicio6;

import java.util.ArrayList;
import java.util.Scanner;

public class Vista {
    private Scanner scanner;

    public Vista() {
        scanner = new Scanner(System.in);
    }

    public void mostrarMenuPrincipal() {
        System.out.println("\n========================================================");
        System.out.println(" SISTEMA DE GESTION AGRO-TECNOLOGICA ");
        System.out.println("========================================================");
        System.out.println(" 1. Listar todos los dispositivos");
        System.out.println(" 2. Buscar dispositivo por ID");
        System.out.println(" 3. Buscar dispositivos por nombre");
        System.out.println(" 4. Ordenar dispositivos por consumo electrico");
        System.out.println(" 5. Salir");
        System.out.println("--------------------------------------------------------");
        System.out.print("Seleccione una opcion: ");
    }

    public void mostrarDispositivos(ArrayList<Dispositivo> dispositivos) {
        if (dispositivos == null || dispositivos.isEmpty()) {
            System.out.println("\nNo hay dispositivos para mostrar.");
            return;
        }
        System.out.println("\n========================================================");
        System.out.println(" LISTADO DE DISPOSITIVOS ");
        System.out.println("========================================================");
        System.out.println("Total: " + dispositivos.size() + " dispositivo(s)\n");
        for (int i = 0; i < dispositivos.size(); i++) {
            System.out.println((i + 1) + ". " + dispositivos.get(i).toString());
        }
        System.out.println();
    }

    public void mostrarDispositivo(Dispositivo dispositivo) {
        if (dispositivo == null) {
            System.out.println("\nDispositivo no encontrado.");
            return;
        }
        System.out.println("\n========================================================");
        System.out.println(" INFORMACION DETALLADA DEL DISPOSITIVO ");
        System.out.println("========================================================");
        System.out.println(dispositivo.getDetallesCompletos());
        System.out.println("\n--- CAPACIDADES ---");
        if (dispositivo instanceof Medible) {
            Medible medible = (Medible) dispositivo;
            System.out.println("- Medible: " + medible.getTipoMedicion() + " (" + medible.getMedicion() + " " + medible.getUnidadMedida() + ")");
        }
        if (dispositivo instanceof Accionable) {
            Accionable accionable = (Accionable) dispositivo;
            System.out.println("- Accionable: " + accionable.getEstadoAccion());
        }
        if (dispositivo instanceof Registrable) {
            System.out.println("- Registrable: Mantiene historial de eventos");
        }
        System.out.println();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println("\n" + mensaje);
    }

    public void mostrarError(String error) {
        System.out.println("\n*** ERROR: " + error);
    }

    public int leerOpcion() {
        try {
            int opcion = scanner.nextInt();
            scanner.nextLine();
            return opcion;
        } catch (Exception e) {
            scanner.nextLine();
            return -1;
        }
    }

    public String leerTexto() {
        return scanner.nextLine().trim();
    }

    public void cerrar() {
        scanner.close();
    }
}
