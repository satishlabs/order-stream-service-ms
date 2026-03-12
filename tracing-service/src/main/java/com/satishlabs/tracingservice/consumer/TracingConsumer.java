package com.satishlabs.tracingservice.consumer;

import com.satishlabs.tracingservice.model.OrderEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class TracingConsumer {

    @KafkaListener(topics = "order-events",groupId = "tracing-group")
    public void consume(OrderEvent event){
        System.out.println("Tracing order "+event.getOrderId());
    }
}
