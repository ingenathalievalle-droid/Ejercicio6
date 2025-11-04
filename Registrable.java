package ejercicio6;

/**
 * Interface para dispositivos que pueden registrar eventos.
 */
public interface Registrable {
    /**
     * Registra un evento con la descripción dada.
     * @param evento descripción del evento a registrar
     */
    void registrarEvento(String evento);

    /**
     * Obtiene el historial de eventos registrados.
     * @return historial como String
     */
    String getHistorial();

    /**
     * Limpia el historial de eventos.
     */
    void limpiarHistorial();
}
