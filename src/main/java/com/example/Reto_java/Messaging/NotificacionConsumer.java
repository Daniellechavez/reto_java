package com.example.Reto_java.Messaging;

import com.example.Reto_java.Config.RabbitMQConfig;
import com.example.Reto_java.Entity.EstadoNotificacion;
import com.example.Reto_java.Service.NotificacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NotificacionConsumer {

    private final NotificacionService notificacionService;

    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
    public void procesarNotificacion(Long notificacionId) {

        System.out.println(">>> [CONSUMER] Mensaje recibido - notificacionId: " + notificacionId);

        try {
            // Simula un procesamiento costoso: envío de correo, integración externa, etc.
            Thread.sleep(3000);

            // Si todo salió bien, marcamos como ENVIADA
            notificacionService.actualizarEstadoProcesamiento(notificacionId, EstadoNotificacion.ENVIADA);

            System.out.println(">>> [CONSUMER] Notificación procesada exitosamente - id: " + notificacionId);

        } catch (Exception e) {
            // Si algo falla durante el procesamiento, marcamos como ERROR
            System.out.println(">>> [CONSUMER] Error procesando notificación - id: " + notificacionId + " - " + e.getMessage());
            notificacionService.actualizarEstadoProcesamiento(notificacionId, EstadoNotificacion.ERROR);
        }
    }
}