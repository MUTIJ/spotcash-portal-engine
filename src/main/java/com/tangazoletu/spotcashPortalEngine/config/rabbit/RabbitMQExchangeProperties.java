package com.tangazoletu.spotcashPortalEngine.config.rabbit;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Data
@Component
@ConfigurationProperties(prefix = "rabbitmq.exchanges")
public class RabbitMQExchangeProperties {
    private String name = "";
    private String type = "";
    private List<ExchangeBinding> bindings = new ArrayList<>();

    @Data
    public static class ExchangeBinding{
        private String routingKey = "";
        private String[] queues = new String[0];
    }
}
