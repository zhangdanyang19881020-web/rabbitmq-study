package com.study.rabbitmq.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

//表示将当前类注册到 Spring IoC 容器中，由 Spring 创建和管理这个对象。
@Component
public class MessageConsumer {
  @RabbitListener(queues = "hello.queue")
  //RabbitListener 的意思是 RabbitMQ 消息监听器。
  //这行代码告诉 Spring：
  //持续监听 hello.queue 队列，一旦有消息到达，就自动调用下面的方法处理消息。
  //不需要自己写 while 循环，也不需要像查询 MySQL 一样反复查询数据。
    public void receiveMessage(String message) {
        System.out.println("收到消息: " + message);
    }
}
