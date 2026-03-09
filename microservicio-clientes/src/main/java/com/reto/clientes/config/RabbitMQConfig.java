package com.reto.clientes.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    public static final String EXCHANGE_NAME = "cliente.exchange";
    public static final String QUEUE_CLIENTE_CREADO = "cliente.creado.queue";
    public static final String ROUTING_KEY_CREADO = "cliente.creado.routing.key";

    @Bean
    public Queue clienteCreadoQueue(){
        return new Queue(QUEUE_CLIENTE_CREADO, true);
    }

    @Bean
    public TopicExchange clienteExchange(){
        return new TopicExchange(EXCHANGE_NAME);
    }

    @Bean
    public Binding bindingClienteCreado(){
        return BindingBuilder.bind(clienteCreadoQueue()).to(clienteExchange()).with(ROUTING_KEY_CREADO);
    }

    @Bean
    public MessageConverter messageConverter(){
        return new JacksonJsonMessageConverter();
    }
}
