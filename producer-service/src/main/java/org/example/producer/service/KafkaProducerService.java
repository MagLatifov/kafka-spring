package org.example.producer.service;


import org.example.common.dto.OrderDto;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {
    private final KafkaTemplate<String, OrderDto> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, OrderDto> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrder(OrderDto orderDto) {
        kafkaTemplate.send("order-topic", orderDto);
    }
}
