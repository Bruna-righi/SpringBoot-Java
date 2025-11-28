package com.personal.cleo.controller;

import com.personal.cleo.domain.User;
import com.personal.cleo.service.HelloWorldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class HomeController {
    @Value("${spring.application.name}")
    private String appName;
    @Autowired
    private HelloWorldService helloWorldService;

    public String index() {
        return "index.html";
    }

    public String getAppName() {
        return appName;
    }

    @PostMapping("/{id}")
    public String helloWorldPost(@PathVariable("id") String id, @RequestBody User body, @RequestParam(value = "filter", defaultValue = "default") String filter) {
        return "Hello " + body.getName() + id + " " + filter;
    }


    @GetMapping
    public String helloWorld() {
        System.out.println(helloWorldService.sayHello());
        return "hello_world.html";
    }
}
