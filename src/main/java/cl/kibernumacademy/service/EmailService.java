package cl.kibernumacademy.service;

public class EmailService implements CanalMethod {
    @Override
    public boolean enviar(String mensaje, String destinatario, String tipoCanal) {
        return true;
    }

    @Override
    public String getNombreCanal() {
        return "EMAIL";
    }
}
