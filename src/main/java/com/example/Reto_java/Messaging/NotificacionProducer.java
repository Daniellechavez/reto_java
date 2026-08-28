package com.example.Reto_java.Messaging;

import com.example.Reto_java.Config.RabbitMQConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NotificacionProducer {

    private final RabbitTemplate rabbitTemplate;

    public void publicarNotificacionCreada(Long notificacionId) {
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE_NAME,
                RabbitMQConfig.ROUTING_KEY,
                notificacionId
        );
        System.out.println(">>> Mensaje publicado en RabbitMQ - notificacionId: " + notificacionId);
    }
}