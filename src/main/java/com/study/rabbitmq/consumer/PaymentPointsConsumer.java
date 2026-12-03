package com.study.rabbitmq.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentPointsConsumer {

    @RabbitListener(queues = "payment.points.queue")
    public void receive(String message) {

        System.out.println("【积分服务】收到：" + message);
        System.out.println("【积分服务】增加用户积分");
    }
}