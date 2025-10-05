package cl.kibernumacademy.service;

import cl.kibernumacademy.model.Notification;
import cl.kibernumacademy.model.NotificationHistory;

import java.time.LocalDateTime;

public class NotificationCenter {
    private final CanalMethod email;
    private final CanalMethod sms;
    private final NotificationHistory historial;

    public NotificationCenter(CanalMethod email, CanalMethod sms, NotificationHistory historial) {
        this.email = email;
        this.sms = sms;
        this.historial = historial;
    }

    public boolean sendNotification(String mensaje, String destinatario, String tipoCanal) {
        if (mensaje == null || mensaje.isEmpty() || destinatario == null || destinatario.isEmpty()) {
            throw new IllegalArgumentException("Mensaje o destinatario inválido");
        }

        boolean resultado;
        if ("EMAIL".equalsIgnoreCase(tipoCanal)) {
            resultado = email.enviar(mensaje, destinatario, tipoCanal);
        } else if ("SMS".equalsIgnoreCase(tipoCanal)) {
            resultado = sms.enviar(mensaje, destinatario, tipoCanal);
        } else {
            throw new IllegalArgumentException("Método de envío desconocido");
        }
        if (resultado) {
            historial.add(new Notification(mensaje, destinatario, tipoCanal, LocalDateTime.now()));
        }
        return resultado;

    }

}
