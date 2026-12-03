package com.study.rabbitmq.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.Binding;
import org.springframework.beans.factory.annotation.Qualifier;

//声明 Spring 配置类
@Configuration
public class DirectExchangeConfig {
    //1.创建直连交换机
    //创建一个名称为 business.direct 的直连交换机。
    //Spring Boot 在连接 RabbitMQ 并自动声明资源时，会根据这个 Bean 创建对应的交换机。
    @Bean
    public DirectExchange businessExchange(){
        return new DirectExchange("business.direct");
    }

    //2.创建订单队列
    @Bean
    public Queue orderQueue(){
        return new Queue("order.queue",true);
    }

    //3.创建短信队列
    @Bean
    public Queue smsQueue(){
        return new Queue("sms.queue",true);
    }

    //4.绑定订单队列
    @Bean
    public Binding orderBinding(
            @Qualifier("orderQueue") Queue queue,
            DirectExchange businessExchange){
        //bind(queue)	绑定哪个队列
        //to(exchange)	绑定哪个交换机
        //with("order")	绑定时指定的路由键
        return BindingBuilder.bind(queue).to(businessExchange).with("order");
    }

    //5.绑定短信队列
    @Bean
    public Binding smsBinding(
            @Qualifier("smsQueue") Queue queue,
            DirectExchange businessExchange
    ){
        return BindingBuilder.bind(queue).to(businessExchange).with("sms");
    }

}
