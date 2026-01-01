package com.radouane.rabbitmicro;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class MessageListener {

    @RabbitListener(queues = MQConfig.QUEUE)
    public void listener(CustomMessage message) {
        System.out.println("=========================================");
        System.out.println("MESSAGE REÇU !");
        System.out.println(message);
        System.out.println("=========================================");
    }
}