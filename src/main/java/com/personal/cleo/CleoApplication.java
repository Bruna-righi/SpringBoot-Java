package com.personal.cleo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

@SpringBootApplication
@Profile("dev")
public class CleoApplication {

	public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(CleoApplication.class, args);
        OrderService orderService = context.getBean(OrderService.class);
        orderService.placeOrder();
	}

}
