package com.demo.consumer;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class KafkaConsumerStream {

    @Bean
    public Consumer<RiderLocation> processRiderLocation() {
        return location -> {
            System.out.println("Received: " + location.getRiderId() + " @ " + location.getLatitude() + ", " + location.getLongitude());
        };
    }

    // DIFFERENT TOPIC
    @Bean
    public Consumer<String> processRiderStatus() {
        return status -> {
            System.out.println("Received: " + status);
        };
    }

}

/*
Groups of consumers :
- Create another consumers running in different port (9091 say). So when u run both consumer then it reads the same messages qk they are not a part of group . So grouped it YML
- When u have multiple consumers running in same group, kafka will divide partitions among them and they both will no longer read same message s
 */
