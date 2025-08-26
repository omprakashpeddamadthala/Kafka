package com.bytes.example.controller;

import com.bytes.example.service.KafkaMessagePublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
@Slf4j
public class EventController {

    private final KafkaMessagePublisher kafkaMessagePublisher;

    @GetMapping("/publish/{message}")
    public ResponseEntity<?> publishMessage(@PathVariable String message){
       try{
           for (int i = 0; i<=10000 ; i++) {
               kafkaMessagePublisher.sendMessageToTopic(message+"-"+i );
           }
           return ResponseEntity.ok("Message published to Kafka topic");
       }catch (Exception exception){
              log.error("Error publishing message to Kafka topic: {}", exception.getMessage());
              return ResponseEntity.status( HttpStatus.INTERNAL_SERVER_ERROR ).body("Error publishing message to Kafka topic");
       }
    }


}
