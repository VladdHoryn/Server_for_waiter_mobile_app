package org.example.mapper;

import org.example.dto.OrderDto;
import org.example.model.Order;

public class OrderMapper {

    public static OrderDto toDto(Order order) {
        return new OrderDto(
                order.getId(),
                order.getTableNumber(),
                order.getDishName(),
                order.getStatus(),
                order.getIsTakeaway(),
                order.getPriority(),
                order.getOrderCode()
        );
    }

    public static Order toEntity(OrderDto dto) {
        Order order = new Order();
        order.setId(dto.getId());
        order.setTableNumber(dto.getTableNumber());
        order.setDishName(dto.getDishName());
        order.setStatus(dto.getStatus());
        order.setIsTakeaway(dto.getIsTakeaway());
        order.setPriority(dto.getPriority());
        order.setOrderCode(dto.getOrderCode());
        return order;
    }
}
