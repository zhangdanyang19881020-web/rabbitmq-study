package com.study.rabbitmq.controller;

import com.study.rabbitmq.producer.FanoutMessageProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/fanout")
public class FanoutMessageController {

    @Autowired
    private FanoutMessageProducer fanoutMessageProducer;

    @PostMapping("/send")
    public String send(
            @RequestParam("message") String message) {

        fanoutMessageProducer.sendMessage(message);

        return "广播消息发送请求已执行：" + message;
    }
}