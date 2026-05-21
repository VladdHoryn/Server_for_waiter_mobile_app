package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.OrderDto;
import org.example.mapper.OrderMapper;
import org.example.model.Order;
import org.example.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository repository;

    public List<OrderDto> getAll() {
        return repository.findAll()
                .stream()
                .map(OrderMapper::toDto)
                .toList();
    }

    public OrderDto getById(Long id) {
        return repository.findById(id)
                .map(OrderMapper::toDto)
                .orElseThrow();
    }

    public OrderDto create(OrderDto dto) {
        Order saved = repository.save(OrderMapper.toEntity(dto));
        return OrderMapper.toDto(saved);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
