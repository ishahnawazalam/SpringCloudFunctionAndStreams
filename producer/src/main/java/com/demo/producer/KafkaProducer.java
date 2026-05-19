package com.demo.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class KafkaProducer {

//    private final KafkaTemplate<String,String > kafkaTemplate;

    // For Sending Object in topic
    private final KafkaTemplate<String,RiderLocation> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, RiderLocation> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

//    @PostMapping("/send")
//    public String sendMessage(@RequestParam String message){
//          kafkaTemplate.send("my-topic",message);
//          return "Message sent: " + message;
//    }

    // Sending Objects in topic

    @PostMapping("/send")
    public String sendMessage(@RequestParam String message){
         RiderLocation location = new RiderLocation("rider1",28.61,77.23);
          kafkaTemplate.send("my-topic-new",location);
          return "Message sent: " + location.getRiderId();
    }

}

/*
- KafkaTemplate is in key-value pair .
- Setup for producer:
  - Maven project with spring web and spring for apache kafka(messaging) dependency
  - write above controller and define configuration for kafka port in yml
  - run docker engine , zookeeper and kafka in docker
  - execute these two command in CMD with the same topic and port as mentioned in yml and code file. Note : Iss time Kafka Consumer nhi bnaye the isiliye CLI use kiye as a consumer
      1) docker exec -it kafka bash
      2) kafka-console-consumer --topic my-topic --bootstrap-server localhost:9092 --group my-group --from-beginning
  - Run code and hit postman with message in Param

- Setup for Consumer:
    - Maven project with spring web and spring for apache kafka(messaging) dependency
    - define configuration in yml and create simple class(no controller) and use @KafkaListener with topic name as above in producer but here you can give any group name
    - change port for Consumer as 8081

- SetUp for CLI(Old):
   - Run two command for starting the container for zookeeper and kafka in docker (command in chatgpt)
   - then visit screenshot for more

- Any topics u passed in producer, it will create that topic if that doesn't exist.
- But this is not always recommended because there is a setting in a kafka i.e., "auto.create.topics.enabled". If this is true only then u are allowed to create a new topic this way if that topic doesn't exist.
- But normally in production mode this won't be the case. So You need to explicitly create the topic. One way is to create topic is using cmd and other is using Java code(config file) for creation of topic.

- U can send objects too in topics . So create RiderLocation class for it.(Iske liye koi consumer nhi banye hai isiliye CLI se consume kar rhe hai)
- Object ko serialize karna padega isiliye yml configuration add krenge iske liye , but jab simple string bhej rhe the tab nhi kar rhe the qk string easily convert ho jaa rha tha "byte array"(doubt chatgpt krna hai) mei but object nhi ho paa rha
- key-serializer : org.apache.kafka.common.serialization.StringSerializer :: Here Key is being serialized as String(coz StringSerializer).
- value-serializer : org.springframework.kafka.support.serializer.JsonSerializer :: Here Value  is being serialized as Json(coz JsonSerializer).
- old version use krna hai sb ka and kafka in pom.
- New ke liye .m2-> repository mei jaa kar tools and com->fasterxml folder mei se jackson folder delete krna and then mvn clean install -U krna
 */