package com.personal.cleo.service;

import org.springframework.stereotype.Service;

@Service
public class HelloWorldService {

    public String sayHello(String name) {
        return "Hello " + name + "!";
    }
}
