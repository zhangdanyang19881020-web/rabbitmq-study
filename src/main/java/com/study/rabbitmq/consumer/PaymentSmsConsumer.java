package com.study.rabbitmq.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentSmsConsumer {

    @RabbitListener(queues = "payment.sms.queue")
    public void receive(String message) {

        System.out.println("【短信服务】收到：" + message);
        System.out.println("【短信服务】发送支付成功通知");
    }
}