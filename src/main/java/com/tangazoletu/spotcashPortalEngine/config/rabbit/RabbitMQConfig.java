package com.tangazoletu.spotcashPortalEngine.config.rabbit;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class RabbitMQConfig {
    private final RabbitMQExchangeProperties[] exchangeProperties;

    @Bean
    public List<Queue> queues() {
        List<Queue> queues = new ArrayList<>();
        if(!ObjectUtils.isEmpty(exchangeProperties)) {
            for (RabbitMQExchangeProperties exchange : exchangeProperties) {
                for(RabbitMQExchangeProperties.ExchangeBinding binding: exchange.getBindings()){
                    String[] exchangeQueues = binding.getQueues();
                    if (exchangeQueues != null) {
                        for (String queueName : exchangeQueues) queues.add(new Queue(queueName, false));
                    }
                }
            }
        }
        return queues;
    }

    @Bean
    public List<Exchange> exchanges() {
        List<Exchange> exchanges = new ArrayList<>();
        if(!ObjectUtils.isEmpty(exchangeProperties)) {
            for(RabbitMQExchangeProperties exchangeProps : exchangeProperties) {
                Exchange exchange;
                switch (exchangeProps.getType()) {
                    case "topic":
                        exchange = new TopicExchange(exchangeProps.getName());
                        break;
                    case "fanout":
                        exchange = new FanoutExchange(exchangeProps.getName());
                        break;
                    case "headers":
                        exchange = new HeadersExchange(exchangeProps.getName());
                        break;
                    case "direct":
                    default:
                        exchange = new DirectExchange(exchangeProps.getName());
                }
                exchanges.add(exchange);
            }
        }

        return exchanges;
    }

    @Bean
    public List<Binding> bindings() {
        List<Binding> bindings = new ArrayList<>();
        /*String[] exchangeNames = environment.getProperty("rabbitmq.exchanges", String[].class);
        if (exchangeNames != null) {
            for (String exchangeName : exchangeNames) {
                String exchangePath = "rabbitmq.exchanges." + exchangeName;
                String routingKey = environment.getProperty(exchangePath + ".routingKey");
                String[] queueNames = environment.getProperty(exchangePath + ".queues", String[].class);
                if (queueNames != null && routingKey != null) {
                    for (String queueName : queueNames) {
                        Queue queue = new Queue(queueName, false);
                        Exchange exchange = new DirectExchange(exchangeName);
                        bindings.add(BindingBuilder.bind(queue).to(exchange).with(routingKey).noargs());
                    }
                }
            }
        }*/

        if(!ObjectUtils.isEmpty(exchangeProperties)) {
            for (RabbitMQExchangeProperties exchangeProps : exchangeProperties) {
                for(RabbitMQExchangeProperties.ExchangeBinding binding: exchangeProps.getBindings()){
                    for (String queueName : binding.getQueues()) {
                        Queue queue = new Queue(queueName, false);
                        Exchange exchange;
                        switch (exchangeProps.getType()) {
                            case "topic":
                                exchange = new TopicExchange(exchangeProps.getName());
                                break;
                            case "fanout":
                                exchange = new FanoutExchange(exchangeProps.getName());
                                break;
                            case "headers":
                                exchange = new HeadersExchange(exchangeProps.getName());
                                break;
                            case "direct":
                            default:
                                exchange = new DirectExchange(exchangeProps.getName());
                        }

                        bindings.add(BindingBuilder.bind(queue).to(exchange).with(binding.getRoutingKey()).noargs());
                    }
                }
            }
        }

        return bindings;
    }

}
