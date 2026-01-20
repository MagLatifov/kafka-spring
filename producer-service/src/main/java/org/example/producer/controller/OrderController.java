package org.example.producer.controller;

import org.example.common.dto.OrderDto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.example.producer.service.KafkaProducerService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final KafkaProducerService kafkaProducerService;

    public OrderController(KafkaProducerService kafkaProducerService) {
        this.kafkaProducerService = kafkaProducerService;
    }

    @PostMapping
    public String createOrder(@RequestBody OrderDto order) {
        kafkaProducerService.sendOrder(order);
        return "Заказ на: " + order.getProduct() + " успешно отправлен в Kafka";
    }

}
