package com.study.rabbitmq.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class SmsConsumer {
    @RabbitListener(queues = "sms.queue")
    public void receiveSms(String message){
        System.out.println("短信消费者收到消息:"+message);
    }
}
