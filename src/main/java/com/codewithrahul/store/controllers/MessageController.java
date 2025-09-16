package com.codewithrahul.store.controllers;

import com.codewithrahul.store.entities.Message;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {
    @RequestMapping("/message")
    public Message sayHello() {
        return new Message("Hello Rahul");
    }
}
