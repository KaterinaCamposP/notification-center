package cl.kibernumacademy.model;

public class Notification {
    private final String mensaje;
    private final String destinatario;
    private final String canal;
    private final java.time.LocalDateTime fecha;

    public Notification(String mensaje, String destinatario, String canal, java.time.LocalDateTime fecha) {
        this.mensaje = mensaje;
        this.destinatario = destinatario;
        this.canal = canal;
        this.fecha = fecha;
    }

    public String getMensaje() {
        return mensaje;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public String getCanal() {
        return canal;
    }

    public java.time.LocalDateTime getFecha() {
        return fecha;
    }
}
