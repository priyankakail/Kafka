package org.example.demo.kafkademo.controller;

import dto.Employee;
import org.example.demo.kafkademo.service.Producer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rest/api")
public class KafkaController {

    @Autowired
    Producer producer;

    //no topic class created, didn't give partition count so will take 1 by default
    //http://localhost:8080/rest/api/producermessage?message=Priyanka
    @GetMapping("/producermessage")
    public void getMessage(@RequestParam("message") String message) {
        producer.sendMessageToTopic(message);
    }

    //with pathvariable
    //http://localhost:8080/rest/api/producermessage/Priyanka
    @GetMapping("/producermessage/{message}")
    public void getSecondMessage(@PathVariable String message) {
        producer.sendMessageToTopic(message);
    }

    //http://localhost:8080/rest/api/producermessage/partition/Priyanka
    //send msg to particular partition
    @GetMapping("/producermessage/partition/{message}")
    public void getMessageToParticularPartition(@PathVariable String message) {
        producer.getMessageToParticularPartition(message);
    }

    //created topic using program ex:createTopic class
    // and gave partition count, sending bulk msgs
    //http://localhost:8080/rest/api/producermessage/topic/Priyanka
    @GetMapping("/producermessage/topic/{message}")
    public void getMessages(@PathVariable String message) {
        for(int i=0;i<= 10000; i++) {
            producer.sendMessageToCreatedTopic(message);
        }
    }

    //http://localhost:8080/rest/api/producermessage/employee
    //send objects
    @PostMapping("/producermessage/employee")
    public ResponseEntity<Employee> getMessages(@RequestBody Employee employee) {
            producer.sendObjectToTopic(employee);
            return ResponseEntity.ok(employee);
    }
}
