package org.example.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderDto {
    private Long id;
    private int tableNumber;
    private String dishName;
    private String status;
    private Boolean isTakeaway;
    private int priority;
    private String orderCode;
}
