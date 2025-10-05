package cl.kibernumacademy.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NotificationTest {
    @Test
    void testCreacionNotificacion() {
        Notification notificacion = new Notification("Mensaje", "destinatario@correo.com", "EMAIL",
                java.time.LocalDateTime.now());

        assertEquals("Mensaje", notificacion.getMensaje());
        assertEquals("destinatario@correo.com", notificacion.getDestinatario());
        assertEquals("EMAIL", notificacion.getCanal());
        assertNotNull(notificacion.getFecha());
    }
}
