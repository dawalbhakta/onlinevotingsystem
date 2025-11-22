package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
	@Autowired
    private EmailService service;

    @GetMapping("/send-test-mail")
    public String send() {
        service.sendEmail("your@mail.com", "Mailtrap Test", "Hello from Spring Boot!");
        return "Mail Sent!";
    }
}

