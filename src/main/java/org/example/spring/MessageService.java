package org.example.spring;

import org.springframework.stereotype.Service;

@Service
public class MessageService {

    public String greet(String name) {
        return "Hello, " + name + "!";
    }

    public String farewell(String name) {
        return "Goodbye, " + name + "!";
    }
}
