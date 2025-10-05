# Testing de un Sistema de Notificaciones

Se aplican pruebas unitarias, el uso de Mocks con Mockito y las
buenas prácticas de desarrollo orientado a pruebas para validar la lógica de un sistema de envío de notificaciones. Se demuestra la comprensión de conceptos como aislamiento de dependencias, verificación de interacciones y escritura de pruebas efectivas y legibles.

• Este proyecto simulará un sistema que permite enviar notificaciones por distintos canales (correo electrónico, SMS).

Funciones a implementar:
• Enviar notificación:
o Debe recibir un mensaje y un destinatario.
o Debe determinar el canal (Email o SMS) y utilizar el canal apropiado para enviarlo.
• Validar contenido del mensaje:
 o No debe enviarse si el mensaje está vacío o el destinatario es nulo.
• Obtener historial de envíos:
 o Registrar los mensajes enviados con fecha y canal utilizado.

Se implementan pruebas unitarias que incluyen:
• Mocks para los canales de envío.
• Uso de @Mock, @InjectMocks, @Captor.
• Verificación de llamadas con verify().
• Lanzamiento de excepciones desde los mocks.
• Sintaxis BDD (given, when, then).

Tecnologias Aplicadas:
Java 17
Maven
JUnit 5
Mockito
JaCoCo