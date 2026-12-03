package com.study.rabbitmq.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//RabbitMQ 的队列对象类型
import org.springframework.amqp.core.Queue;

//声明这是一个 Spring 配置类
@Configuration
public class RabbitMQConfig {
    @Bean
    //将方法返回的对象注册到 Spring 容器
    //方法名称，也是默认 Bean 名称
    public Queue helloQueue(){
        //"hello.queue"	RabbitMQ 中的实际队列名称
        //true 设置队列持久化
        return new Queue("hello.queue",true);
    }
}
