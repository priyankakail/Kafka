package org.example.demo.consumerapplication.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class MultipeConsumerInstances {

    @KafkaListener(topics = "NewTopic" , groupId = "group3")
    public void listenToTopic1(String message) {
        System.out.println("Consumer listening to topic1 , the message is" + message);
    }

    @KafkaListener(topics = "NewTopic" , groupId = "group3")
    public void listenToTopic2(String message) {
        System.out.println("Consumer listening to topic2 , the message is" + message);
    }

    @KafkaListener(topics = "NewTopic" , groupId = "group3")
    public void listenToTopic3(String message) {
        System.out.println("Consumer listening to topic3 , the message is" + message);
    }

    @KafkaListener(topics = "NewTopic" , groupId = "group3")
    public void listenToTopi4(String message) {
        System.out.println("Consumer listening to topic4 , the message is" + message);
    }

    @KafkaListener(topics = "NewTopic" , groupId = "group3")
    public void listenToTopic5(String message) {
        System.out.println("Consumer listening to topic5 , the message is" + message);
    }
}

