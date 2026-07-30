package org.example.demo.kafkademo.service;

import dto.Employee;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ObjectConsumer {

    @KafkaListener(topics = "EmployeeTopic" , groupId = "objectgrp")
    public void listenToEmployeeTopic(Employee employee) {
        System.out.println("Consumer listening to EmployeeTopic , the employee is" + employee);
    }
}
