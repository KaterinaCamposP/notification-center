package cl.kibernumacademy.service;

public interface CanalMethod {
    boolean enviar(String mensaje, String destinatario, String tipoCanal);

    String getNombreCanal();
}
