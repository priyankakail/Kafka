package org.example.demo.kafkademo.Topics;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class createTopic {

    @Bean
    public NewTopic CreateTopic() {
        return new NewTopic("NewTopic",  5, (short) 1);
    }
}
