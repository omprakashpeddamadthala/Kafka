package com.bytes.example.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaMessagePublisher {

    private final KafkaTemplate<String,Object> kafkaTemplate;

    public void sendMessageToTopic(String message){
       CompletableFuture<SendResult<String,Object>> future = kafkaTemplate.send( "style-topic", message );
        future.whenComplete( (result,exception) ->{
            if(exception == null){
                log.info("Sent message=[" + message + "] with offset=[" + result.getRecordMetadata().offset() + "]");
            }else{
                log.info("Unable to send message=[" + message + "] due to : " + exception.getMessage());
            }
        } );
    }
}
