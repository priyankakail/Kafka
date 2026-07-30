package org.example.demo.kafkademo.service;

import dto.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class Producer {

    @Autowired
    KafkaTemplate<String, Object> kafkaTemplate;

    public void sendMessageToTopic(String message) {
        kafkaTemplate.send("topic123", message);
    }

    //created topic using program ex:createTopic class
    public void sendMessageToCreatedTopic(String message) {
        kafkaTemplate.send("NewTopic", message);
    }

    //created topic using program ex:createTopic class
    public void getMessageToParticularPartition(String message) {
        kafkaTemplate.send("ParticularPartitionTopic", 0, null, "hi");
        kafkaTemplate.send("ParticularPartitionTopic", 1, null, "hello");
        kafkaTemplate.send("ParticularPartitionTopic", 2, null, "welcome");
        kafkaTemplate.send("ParticularPartitionTopic", 0, null, "bye");
        kafkaTemplate.send("ParticularPartitionTopic", 1, null, "good morning");
    }


    //Sending objects
    public void sendObjectToTopic(Employee employee) {
        System.out.println("Sending employee to EmployeeTopic: " + employee);
        kafkaTemplate.send("EmployeeTopic", employee);
    }
}
