package org.example.consumer.service;

import lombok.RequiredArgsConstructor;
import org.example.common.dto.OrderDto;
import org.example.common.model.Order;
import org.example.common.model.User;
import org.example.common.repository.OrderRepository;
import org.example.common.repository.UserRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaConsumerService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    @KafkaListener(topics = "order-topic", groupId = "order-group")
    public void listen(OrderDto order) {

        if (order != null) {

            User user = new User();

            if (order.getUserId() != null) {
                // Если добавляем заказ для существующего пользователя
                //то ищем его
                user = userRepository.findById(order.getUserId()).
                        orElseThrow(() -> new RuntimeException("Потьзователь не найден..."));
            } else if (order.getUser() != null) {
                user.setName(order.getUser().getName());
                user.setEmail(order.getUser().getEmail());
                user = userRepository.save(user);
            }

            Order orderEntity = new Order();
            orderEntity.setProduct(order.getProduct());
            orderEntity.setAmount(order.getAmount());
            orderEntity.setUser(user);
            orderRepository.save(orderEntity);

            System.out.println("=== Заказ успешно созранен! ===");

            System.out.println("=== Получен новый заказ! ===");
            System.out.println("Продукт: " + order.getProduct());
            System.out.println("Сумма: " + order.getAmount());
            System.out.println("Имя клиента: " + user.getName());
            System.out.println("Email клиента: " + user.getEmail());

        }

    }

}
