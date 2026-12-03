package com.study.rabbitmq.config;

import com.study.rabbitmq.producer.DirectMessageProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/direct")
public class DirectMessageController {

    @Autowired
    private DirectMessageProducer directMessageProducer;

    @PostMapping("/send")
    public String send(
            @RequestParam("routingKey") String routingKey,
            @RequestParam("message") String message
    ){
        directMessageProducer.sendMessage(routingKey,message);
        return "发送请求已执行:" +message;
    }
}
