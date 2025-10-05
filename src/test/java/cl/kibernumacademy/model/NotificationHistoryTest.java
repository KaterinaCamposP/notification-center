package cl.kibernumacademy.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NotificationHistoryTest {
    @Test
    void testAgregarYObtenerHistorial() {
        NotificationHistory historial = new NotificationHistory();
        Notification notificacion = new Notification("Mensaje", "destinatario", "EMAIL", java.time.LocalDateTime.now());
        historial.add(notificacion);

        assertEquals(1, historial.getNotifications().size());
        assertEquals(notificacion, historial.getNotifications().get(0));
    }
}