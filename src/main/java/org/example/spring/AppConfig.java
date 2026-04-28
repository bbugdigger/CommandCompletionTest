package org.example.spring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public MessageService messageService() {
        return new MessageService();
    }

    // INTENTIONALLY MISSING: a @Bean method for UserController
    // -- tests "Generate @Bean method" / framework-aware suggestions

    // INTENTIONALLY MISSING: a @Bean method for IncompleteSpringService
    // -- tests Spring bean wiring command suggestions
}
