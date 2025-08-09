package com.example.banksim.service;

import org.aspectj.lang.annotation.AfterReturning;
import org.springframework.stereotype.Component;


@Component
public class LoggingService implements ILoggingService{

    String path;

    public void log(String log){
        System.out.println(log);
    }
}
