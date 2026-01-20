package org.example.common.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.common.model.User;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDto {
   // private Long id;
    private Double amount;
    private String product;
    private Long userId;
    private User user;
}
