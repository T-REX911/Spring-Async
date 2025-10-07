package com.trex.async.controller;

import com.trex.async.service.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api")
public class Controller {
    @Autowired
    Service service;
    @GetMapping("/async")
    public String runAsync() throws InterruptedException {
        LocalDate today = LocalDate.now();
        service.executeAsyncTask();
        service.executeAsyncTaskWithConf();
        return today +" Async Task Executed..!";
    }

    @GetMapping("/time")
    public String time(){
        return service.getTime();
    }
}
