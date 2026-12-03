package com.study.rabbitmq.controller;

import com.study.rabbitmq.producer.MessageProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

//表示当前类是一个 REST API 控制器，负责接收 HTTP 请求，并将方法返回值直接返回给客户端。
@RestController
//定义当前 Controller 的统一接口路径。
@RequestMapping("/message")
public class MessageController {
    //注入生产者，由 Spring 容器创建并维护
    @Autowired
    //从 Spring IoC 容器中自动获取你之前创建的 MessageProducer 对象。
    private MessageProducer messageProducer;

    //浏览器访问 /message/send?message=xxx 即可向 hello.queue 发送一条消息
    @PostMapping("/send")
    public String send(@RequestParam("message") String message) {
        messageProducer.sendMessage(message);
        return "消息已发送：" + message;
    }
}
