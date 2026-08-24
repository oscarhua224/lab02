package num2;

public interface Notificable {

    /**
     * Envía una notificación con el mensaje indicado al destinatario.
     *
     * @param mensaje contenido de la notificación a enviar
     */
    void enviarNotificacion(String mensaje);
}
