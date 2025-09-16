package com.codewithrahul.store.mappers;

import com.codewithrahul.store.dtos.OrderDto;
import com.codewithrahul.store.entities.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    OrderDto toDto(Order order);
}
