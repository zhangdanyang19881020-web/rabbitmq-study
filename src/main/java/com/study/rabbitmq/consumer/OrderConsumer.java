package com.study.rabbitmq.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderConsumer {
    @RabbitListener(queues = "order.queue")
    public void receiveOrder(String message) {
        System.out.println("Received order: " + message);
    }
}
