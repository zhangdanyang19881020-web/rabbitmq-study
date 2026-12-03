package com.study.rabbitmq.producer;

import org.springframework.beans.factory.annotation.Autowired;

//告诉 Spring：将 MessageProducer 这个类交给 Spring 容器管理。
import org.springframework.stereotype.Service;
//自动注入 Spring Boot 配置好的 RabbitTemplate 对象，不需要自己 new。
import org.springframework.amqp.rabbit.core.RabbitTemplate;



@Service
public class MessageProducer {
    @Autowired
    private RabbitTemplate rabbitTemplate;
    public void sendMessage(String message){
        //这个方法负责转换并发送消息。
        //在这里使用默认交换机，hello.queue 是路由键，消息会被发送到同名队列。
        rabbitTemplate.convertAndSend("hello.queue",message);
        System.out.println("发送消息"+message);
    }
}
