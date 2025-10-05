package cl.kibernumacademy.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;

import static org.mockito.BDDMockito.*;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import java.util.List;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

//GREEN IMPORTS
import cl.kibernumacademy.model.NotificationHistory;
import cl.kibernumacademy.model.Notification;

@ExtendWith(MockitoExtension.class) // Habilita Mockito con JUnit5 para inyección de mocks
public class NotificationCenterTest {

    @Mock // Simula el canal de envío por Email
    private CanalMethod servicioEmail;

    @Mock // Simula el canal de envío por SMS
    private CanalMethod servicioSms;

    @Mock // Simula el historial de notificaciones
    private NotificationHistory notificationHistorial;

    @Captor // Captura los valores del objeto Notification para verificar datos
    private ArgumentCaptor<Notification> notificationCaptor;

    @InjectMocks // Inyecta los mocks simulados en la clase NotificationCenter
    private NotificationCenter notificationCenter;

    @BeforeEach
    void setUp() {
        // Inicializa NotificationCenter con mocks antes de cada test
        notificationCenter = new NotificationCenter(servicioEmail, servicioSms, notificationHistorial);
    }

    // Validar que se envíe notificación por Email correctamente
    @Test
    void testEnviarNotificacion_Email_Exito() {
        // GIVEN
        given(servicioEmail.enviar("Hola", "Usuario", "EMAIL")).willReturn(true);
        // WHEN
        boolean resultado = notificationCenter.sendNotification("Hola", "Usuario", "EMAIL");
        // THEN
        assertTrue(resultado);
        verify(servicioEmail).enviar("Hola", "Usuario", "EMAIL");
        verify(notificationHistorial).add(any(Notification.class));
    }

    // Validar que se envíe notificación por SMS correctamente
    @Test
    void testEnviarNotificacion_SMS_Exito() {
        // GIVEN
        given(servicioSms.enviar("Hola", "Usuario", "SMS")).willReturn(true);
        // WHEN
        boolean resultado = notificationCenter.sendNotification("Hola", "Usuario", "SMS");
        // THEN
        assertTrue(resultado);
        verify(servicioSms).enviar("Hola", "Usuario", "SMS");
        verify(notificationHistorial).add(any(Notification.class));
    }

    // Validar que no se envíe notificación si el mensaje es vacío

    @Test
    void testEnviarNotificacion_MensajeInvalido() {
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> notificationCenter.sendNotification("", "Usuario", "EMAIL"));
        assertEquals("Mensaje o destinatario inválido", exception.getMessage());
    }

    // Validar que no se envíe notificación si el destinatario es nulo
    @Test
    void testEnviarNotificacion_DestinatarioNulo() {
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> notificationCenter.sendNotification("Hola", null, "EMAIL"));
        assertEquals("Mensaje o destinatario inválido", exception.getMessage());
    }

    // Validar que se lanza excepción si el canal es desconocido
    @Test
    void testEnviarNotificacion_CanalDesconocido() {
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> notificationCenter.sendNotification("Hola", "Usuario", "???"));
        assertEquals("Método de envío desconocido", exception.getMessage());
    }

    // Validar que si el canal falla, no se guarda historial
    @Test
    void testEnviarNotificacion_FalloCanal() {
        // GIVEN
        given(servicioEmail.enviar("Hola", "Usuario", "EMAIL")).willReturn(false);

        // WHEN
        boolean resultado = notificationCenter.sendNotification("Hola", "Usuario", "EMAIL");

        // THEN
        assertFalse(resultado); // Debería fallar el envío
        verify(servicioEmail).enviar("Hola", "Usuario", "EMAIL");
        verify(notificationHistorial, never()).add(any(Notification.class)); // No se guarda en historial
    }

    // Validar que se registra en historial correctamente usando captor
    @Test
    void testEnviarNotificacionHistorial_Captor() {
        // GIVEN
        given(servicioEmail.enviar("Hola", "Usuario", "EMAIL")).willReturn(true);
        // WHEN
        notificationCenter.sendNotification("Hola", "Usuario", "EMAIL");
        // THEN
        verify(notificationHistorial).add(notificationCaptor.capture());
        Notification notification = notificationCaptor.getValue();
        assertEquals("Hola", notification.getMensaje());
        assertEquals("Usuario", notification.getDestinatario());
        assertEquals("EMAIL", notification.getCanal());

    }

    @Test
    void testEnviarNotificacionHistorial_Exito() {
        // GIVEN
        NotificationHistory realHistorial = new NotificationHistory();
        notificationCenter = new NotificationCenter(servicioEmail, servicioSms, realHistorial);
        given(servicioSms.enviar("Hola", "Usuario", "SMS")).willReturn(true);

        // WHEN
        boolean resultado = notificationCenter.sendNotification("Hola", "Usuario", "SMS");

        // THEN
        assertTrue(resultado);
        List<Notification> historial = realHistorial.getNotifications();
        assertEquals(1, historial.size());
        Notification notificacion = historial.get(0);
        assertEquals("Hola", notificacion.getMensaje());
        assertEquals("Usuario", notificacion.getDestinatario());
        assertEquals("SMS", notificacion.getCanal());
    }

}
