package com.tangazoletu.spotcashPortalEngine.config.rabbit;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import java.util.Map;

@Service
@Slf4j
@Valid
@RequiredArgsConstructor
public class RabbitMQSender {
    private final RabbitTemplate rabbitTemplate;

    public void send(@NotEmpty String exchange, @NotEmpty String routingKey, @NotEmpty String message) {
        try {
            rabbitTemplate.convertAndSend(exchange, routingKey, message);
            log.info("Sent message to exchange " + exchange + " with routing key " + routingKey + ": " + message);
        }
        catch (Exception e) {
            log.error("FAILED TO SEND MESSAGE. ERROR: {}", e.getMessage());
            e.printStackTrace();
        }
    }
}
