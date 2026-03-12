package com.satishlabs.orderstreamservice.scheduler;

import com.satishlabs.orderstreamservice.service.CsvReaderService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.FileNotFoundException;

@Component
public class CsvScheduler {

    private final CsvReaderService service;

    public CsvScheduler(CsvReaderService service) {
        this.service = service;
    }
    @Scheduled(cron = "0 0 2 * * ?")
    public void runJob() throws FileNotFoundException {
        System.out.println("Starting CSV Processing");
        service.processCSV();
    }
}
