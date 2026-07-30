package org.example.demo.kafkademo.service;

import dto.Employee;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Service;

@Service
public class Consumer {

    @KafkaListener(topics = "topic123" , groupId = "group1")
    public void listenToTopic(String message) {
        System.out.println("Consumer listening to topic , the message is" + message);
    }

    //consume msg from particular partition
    @KafkaListener(groupId = "consumerpartition", topicPartitions = {@TopicPartition(topic = "ParticularPartitionTopic", partitions = {"1"})})
    public void getMessageFromParticularPartition(String message) {
        System.out.println("Consumer listening to topic , the message is" + message);
    }
}
