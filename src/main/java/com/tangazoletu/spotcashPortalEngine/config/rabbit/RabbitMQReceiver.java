package com.tangazoletu.spotcashPortalEngine.config.rabbit;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageProperties;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class RabbitMQReceiver {
    //TODO: ANY RECEIVERS SHOULD BE ADDED HERE!!

    /*@RabbitListener(queues = "BILL_PAYMENT")
    public void depositListener(Message message) {
        MessageProperties properties = message.getMessageProperties();
        String exchange = properties.getReceivedExchange();
        String routingKey = properties.getReceivedRoutingKey();
        String body = new String(message.getBody());

        log.info("Received message: " + body);
        log.info("From exchange: " + exchange);
        log.info("With routing key: " + routingKey);
    }*/
}
