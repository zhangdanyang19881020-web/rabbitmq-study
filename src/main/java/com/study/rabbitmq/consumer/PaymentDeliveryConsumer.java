package com.study.rabbitmq.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentDeliveryConsumer {

    @RabbitListener(queues = "payment.delivery.queue")
    public void receive(String message) {

        System.out.println("【发货服务】收到：" + message);
        System.out.println("【发货服务】通知仓库发货");
    }
}