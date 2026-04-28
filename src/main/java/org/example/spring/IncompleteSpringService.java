package org.example.spring;


import org.springframework.beans.factory.annotation.Autowired;

// INTENTIONALLY MISSING: @Service / @Component annotation
// -- tests "Add Spring annotation" framework-aware suggestions
public class IncompleteSpringService {

    // INTENTIONALLY MISSING: @Autowired MessageService dependency
    // -- tests Spring bean wiring suggestions when typing `..` in class body

    public String processMessage(String input) {
        // would normally call messageService.greet(input)
        return input;
    }
}
