package com.satishlabs.orderstreamservice.service;

import com.satishlabs.orderstreamservice.model.OrderEvent;
import com.satishlabs.orderstreamservice.producer.OrderEventProducer;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

@Service
public class CsvReaderService {
    private final OrderEventProducer producer;

    public CsvReaderService(OrderEventProducer producer) {
        this.producer = producer;
    }

    public void processCSV() throws FileNotFoundException {
        String file ="E:\\Dev\\order-stream-service-ms\\orders.csv";
        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String line;
            while ((line = br.readLine()) != null){
                String[] data  = line.split(",");
                OrderEvent event = new OrderEvent(
                        data[0],
                        data[1],
                        Double.parseDouble(data[2])
                );
                producer.send(event);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
