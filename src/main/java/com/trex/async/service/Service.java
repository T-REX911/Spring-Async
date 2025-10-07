package com.trex.async.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;

import java.time.LocalDateTime;

@org.springframework.stereotype.Service
@Slf4j
public class Service {

    @Async
    public void executeAsyncTask() throws InterruptedException {
        for(int i = 1; i<= 10; i++){
            Thread.sleep(5000);
            log.info("Async Task Running : "+ Thread.currentThread().getName() );
        }
    }

    @Async("AsyncTaskExecutor")
    public void executeAsyncTaskWithConf() throws InterruptedException {
        for(int i = 1; i<= 10; i++){
            Thread.sleep(5000);
            log.info("Async Task Running With Conf: "+ Thread.currentThread().getName() );
        }
    }

    public String getTime() {

        LocalDateTime dateTime = LocalDateTime.now();
        log.info("Normal Task "+ Thread.currentThread().getName() + " " + LocalDateTime.now() );
        return "Current Time  : "+dateTime;
    }
}
