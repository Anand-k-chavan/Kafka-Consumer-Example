package com.javatechie.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Service;

import com.javatechie.dto.Customer;


@Service
public class KafkaMessageListener {

    Logger logger = LoggerFactory.getLogger(KafkaMessageListener.class);

    @KafkaListener(topics = "java-kafka-demo", groupId = "jt-group", 
    		topicPartitions = {@TopicPartition(topic = "java-kafka-demo1", partitions = {"2"})})
    public void consume(String customer){
         logger.info("consumer1 consume the message {} ", customer.toString());
	 
        }
    
//    @KafkaListener(topics = "javatechie_demo2", groupId = "jt-group")
//    public void consume2(String message){
//         logger.info("consumer2 consume the message {} ", message);
//    }
//    
//    @KafkaListener(topics = "javatechie_demo2", groupId = "jt-group")
//    public void consume3(String message){
//         logger.info("consumer3 consume the message {} ", message);
//    }
//    
//    @KafkaListener(topics = "javatechie_demo2", groupId = "jt-group")
//    public void consume4(String message){
//         logger.info("consumer4 consume the message {} ", message);
//    }

}
