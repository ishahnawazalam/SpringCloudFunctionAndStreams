// 2.

package com.demo.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumerGroups {

//    @KafkaListener(topics = "my-topic", groupId = "my-new-group")
//    public void listen1(String message){
//        System.out.println("Received Message 1: " + message);
//    }

//    @KafkaListener(topics = "my-topic", groupId = "my-new-group-1")
//    public void listen2(String message){
//        System.out.println("Received Message 2: " + message);
//    }

//     Same group
//    @KafkaListener(topics = "my-topic", groupId = "my-new-group")
//    public void listen2(String message){
//        System.out.println("Received Message 2: " + message);
//    }

    // receiving object from topic
//    @KafkaListener(topics = "my-topic-new", groupId = "my-new-group-rider")
//    public void listen2(RiderLocation location){
//        System.out.println("Received location: " + location.getRiderId() + " : " + location.getLatitude() + " : " + location.getLongitude());
//    }
}

/*
* Consumers group ::
- Right now we have only one consumer.
- But we can create multiple consumer .
- Here we create a multiple consumer with different group name in same file but ideally in production grade application u will have consumer in different applications on different servers listening or consuming messages
- Run and hit postman . Output : Both consumer consumes the messages
- So whatever you are sending to the topics it's going to all the consumers that are listening in unique groups
- If u create multiple consumer with same group name then only one consumer are listening the message, other consumer will not listen. In fact, Other Consumer is listening but didn't get the message.

Note : "__consumer_offsets" is a topic which is internally created by Kafka itself to manage consumer partitions offsets.

-> Same configuration in yml as in producer for receiving object from topic
*/

/*
SPRING CLOUD FUNCTION NOTES:
- Spring cloud function lets you write one java function - a Supplier, Function or Consumer -- then bind it to HTTP, Kafka, or Lambda by configuration alone.
 */

/*
Comment all code for learning Spring cloud stream
 */
