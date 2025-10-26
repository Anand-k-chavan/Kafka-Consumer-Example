package com.javatechie;

import org.junit.jupiter.api.Test;
import com.javatechie.dto.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.KafkaContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import static org.awaitility.Awaitility.await;

import lombok.extern.slf4j.Slf4j;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
@Slf4j
class KafkaConsumerExampleApplicationTests {

    @Container
	static KafkaContainer kafka = new KafkaContainer(DockerImageName.parse("confluentinc/cp-kafka:5.5.3"));

    @DynamicPropertySource
    public static void initKafkaProperties(DynamicPropertyRegistry registry){
        registry.add("spring.kafka.bootstrap-servers", kafka::getBootstrapServers);
        await().pollInterval(Duration.ofSeconds(3))
        .atMost(10, TimeUnit.SECONDS).untilAsserted(() ->{
        		//    assert statement
        	});
    }
    
    
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;
    
    @Test
    public void testConsumeEvents() throws Exception {
        Customer customer = new Customer(123, "Test", "test@gmail.com", "746474638");
        kafkaTemplate.send("java-kafka-demo1", customer);
    }


}
