package com.study.rabbitmq.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FanoutExchangeConfig {

    // 1. 创建广播交换机
    @Bean
    public FanoutExchange paymentExchange() {
        return new FanoutExchange("payment.fanout");
    }

    // 2. 创建短信队列
    @Bean
    public Queue paymentSmsQueue() {
        return new Queue("payment.sms.queue", true);
    }

    // 3. 创建积分队列
    @Bean
    public Queue paymentPointsQueue() {
        return new Queue("payment.points.queue", true);
    }

    // 4. 创建发货队列
    @Bean
    public Queue paymentDeliveryQueue() {
        return new Queue("payment.delivery.queue", true);
    }

    // 5. 绑定短信队列
    @Bean
    public Binding paymentSmsBinding(
            @Qualifier("paymentSmsQueue") Queue queue,
            FanoutExchange paymentExchange) {

        return BindingBuilder.bind(queue)
                .to(paymentExchange);
    }

    // 6. 绑定积分队列
    @Bean
    public Binding paymentPointsBinding(
            @Qualifier("paymentPointsQueue") Queue queue,
            FanoutExchange paymentExchange) {

        return BindingBuilder.bind(queue)
                .to(paymentExchange);
    }

    // 7. 绑定发货队列
    @Bean
    public Binding paymentDeliveryBinding(
            @Qualifier("paymentDeliveryQueue") Queue queue,
            FanoutExchange paymentExchange) {

        return BindingBuilder.bind(queue)
                .to(paymentExchange);
    }
}