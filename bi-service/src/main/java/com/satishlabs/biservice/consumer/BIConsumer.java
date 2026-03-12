package com.satishlabs.biservice.consumer;

import com.satishlabs.biservice.model.OrderEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class BIConsumer {

    @KafkaListener(topics = "order-events", groupId = "bi-group")
    public void consume(OrderEvent event){
        System.out.println("Sending order to analytics "+event.getOrderId());
    }
}
