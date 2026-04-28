package org.example.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private MessageService messageService;

    // INTENTIONALLY MISSING: dependency on IncompleteSpringService
    // -- tests "Add @Autowired field" / Spring bean wiring suggestions

    // INTENTIONALLY MISSING: constructor injection variant
    // -- tests Spring-aware "Generate constructor" suggestions

    @GetMapping("/{name}/greet")
    public String greetUser(@PathVariable String name) {
        return messageService.greet(name);
    }

    @GetMapping("/{name}/farewell")
    public String farewellUser(@PathVariable String name) {
        return messageService.farewell(name);
    }
}
