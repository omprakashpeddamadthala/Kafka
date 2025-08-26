package com.bytes.example.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaMessageListener {

    @KafkaListener(topics = "style-topic", groupId = "${spring.kafka.producer.group-id}")
    public void consume1(String message){
        log.info( "Consumer1 consume message {} ",message );
    }

    @KafkaListener(topics = "style-topic", groupId = "${spring.kafka.producer.group-id}")
    public void consume2(String message){
        log.info( "Consumer2 consume message {} ",message );
    }


    @KafkaListener(topics = "style-topic", groupId = "${spring.kafka.producer.group-id}")
    public void consume3(String message){
        log.info( "Consumer3 consume message {} ",message );
    }


    @KafkaListener(topics = "style-topic", groupId = "${spring.kafka.producer.group-id}")
    public void consume4(String message){
        log.info( "Consumer4 consume message {} ",message );
    }
}




