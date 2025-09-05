package com.realTimeApplication.chat.message;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;


@SpringBootApplication
@ComponentScan(basePackages = "com.realTimeApplication.chat.message")
@EnableDiscoveryClient
public class MessageServiceApplication 
{
    public static void main(String[] args) 
    {
        SpringApplication.run(MessageServiceApplication.class, args);
    }
}


