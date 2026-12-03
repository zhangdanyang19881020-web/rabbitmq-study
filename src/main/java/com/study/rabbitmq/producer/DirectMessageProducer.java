package com.study.rabbitmq.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

@Service
public class DirectMessageProducer {
    @Autowired
    private RabbitTemplate rabbitTemplate;
    //参数	含义
    //business.direct指定交换机名称
    //routingKey指定消息的路由键
    //message实际发送的消息内容
    public void sendMessage(String routingKey,String message) {
        rabbitTemplate.convertAndSend("business.direct", routingKey, message);
        System.out.println("路由键: " + routingKey);
        System.out.println("发送消息: " + message);
    }

}
