// 1.
// Spring Cloud Function

package com.demo.producer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;

@Configuration
public class FunctionsClass {

    @Bean
    public Function<String,String> upperCase() {
        return value -> value.toUpperCase();
    }
}

/*
- After creating this, Add configuration in yml for this active function

* Spring Cloud Streams:
-It lets you write plain java function and then "bind" them to messaging destinations(topic,queues) without writing any broker-specific code.
- It is a lightweight framework which is a part of spring cloud project and is used for building event driven microservices.
*/
