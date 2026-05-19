// Spring  Cloud Streams
// Without Kafka specific code we are going to send the data to the topic.

package com.demo.producer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.util.MimeTypeUtils;

import java.util.Random;
import java.util.function.Supplier;

@Configuration
public class KafkaProducerStreams {

    // Creating a Supplier function which send Rider Location to a Kafka Topic
    // We need to set configuration in YML too which decide where to send the data in Kafka topic and how it supposed to be sent.(Qk jo return kr rhe niche wo khi to bhejna padega naa)
    @Bean
    public Supplier<RiderLocation> sendRiderLocation() {
        Random random = new Random();
        return () -> {
            String riderId = "rider" + random.nextInt(20);
//            RiderLocation location = new RiderLocation("rider123",16.7,88.2 );

            // For different Partition
            RiderLocation location = new RiderLocation(riderId,16.7,88.2 );
            System.out.println("Sending: " + location.getRiderId());
            return location;
        };
    }

    // WORKING WITH DIFFERENT TOPICS
    @Bean
    public Supplier<Message<String>> sendRiderStatus() {
        Random random = new Random();
        return () -> {
            String riderId = "rider" + random.nextInt(20);
            String status = random.nextBoolean() ? "Ride Started" : "Ride Completed";
            System.out.println("Sending: " + status);
            return MessageBuilder.withPayload(riderId + ":" + status)
                    .setHeader(KafkaHeaders.KEY, riderId.getBytes())
                    .setHeader(MessageHeaders.CONTENT_TYPE, MimeTypeUtils.TEXT_PLAIN)
                    .build();
        };
    }

}
/*
- Spring cloud streams uses spring cloud function internally to turn ur function into event driven  kafka or any other messaging producers or consumer automatically.(Isliye if u comment spring cloud function dependency then it still work )
- For this class, we listen it using cmd not creating Consumer class for this
- Img attach to static folder (CLI command related to this)
- Note : It is producing a continuous stream of msg , but we just returns it ones. Bcz of using suppliers, It is sending a continuous amount of msg. This is how stream cloud streams treats a supplier
- you can control this too in yml under stream(har 5 sec mei generate krega):
               Stream:
                poller:
                 fixed-delay : 5000
- If u want to use Rabbit MQ then just change dependency to RabbitMq(this one : <artifactId>spring-cloud-stream-binder-kafka</artifactId>) and also need to change yml file little bit.
- Now Creating consumers class for this Producer(isse phle CLI se consume kar rhe the)
- How you can send the messages to different partitions in the same topic ?
Ans : For this we need to choose those topic which has some partitions.For that i choose my-topic as topic and now we start listening to this particular topic. Update consumer yml for topic change(destination: my-topic)
Now, when we run producer then it start producing the message but it consumes in the same partition i.e., partition:0 , why ? kafka uses msg key which is rider123(here) and it generates the hash based on the key and based on hash it is sending msg to the partition since key rider123(here) is always same for all the msg, so kafka always hashes it to the same partition.
So, we need to generate some random key(riderId here). For that we need to change our producer logic.

- Different Topic:
  - create another method which send status message of Rider to different topic which i create in yml producer.
  - Consumer mei consumer method bna rhe status consume krne ke liye
*/
