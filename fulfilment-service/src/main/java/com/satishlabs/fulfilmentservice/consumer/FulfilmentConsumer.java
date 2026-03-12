package com.satishlabs.fulfilmentservice.consumer;

import com.satishlabs.fulfilmentservice.model.OrderEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class FulfilmentConsumer {

    @KafkaListener(topics = "order-events", groupId = "fulfilment-group")
    public void consume(OrderEvent event){
        System.out.println("Updating fulfilment for order "+event.getOrderId());
    }
}
