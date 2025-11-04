package ejercicio6;

public class Principal {
    public static void main(String[] args) {
        System.out.println("========================================================");
        System.out.println(" ");
        System.out.println(" COOPERATIVA AGRO-TECNOLOGICA ");
        System.out.println(" Sistema de Gestion de Dispositivos ");
        System.out.println(" ");
        System.out.println(" CC2008 - Programacion Orientada a Objetos ");
        System.out.println(" Semestre II, 2025 ");
        System.out.println(" ");
        System.out.println("========================================================");
        System.out.println("\nInicializando sistema...");

        Catalogo catalogo = new Catalogo();
        Vista vista = new Vista();
        Controlador controlador = new Controlador(catalogo, vista);

        catalogo.inicializarCatalogo();
        System.out.println("Carga inicial completada: " + catalogo.getTotalDispositivos() + " dispositivos registrados.");
        controlador.iniciar();
    }
}
