package com.codewithrahul.store.services;

import com.codewithrahul.store.dtos.OrderDto;
import com.codewithrahul.store.exceptions.OrderNotFoundException;
import com.codewithrahul.store.mappers.OrderMapper;
import com.codewithrahul.store.repositories.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;
@AllArgsConstructor
@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final AuthService authService;

    public List<OrderDto> getAllOrders() {
        var user = authService.getCurrentUser();
        var orders = orderRepository.getOrdersByCustomer(user);
        return orders.stream().map(orderMapper::toDto).toList();
    }

    public OrderDto getOrder(Long orderId) {
        var order = orderRepository
                    .getOrderWithItems(orderId)
                    .orElseThrow(OrderNotFoundException::new);

        var user = authService.getCurrentUser();
        if(!order.isPlacedBy(user))
            throw new AccessDeniedException("You are not authorized to view this order.");

         return orderMapper.toDto(order);
    }
}
