package com.codewithrahul.store.mappers;

import com.codewithrahul.store.dtos.CartDto;
import com.codewithrahul.store.dtos.CartItemDto;
import com.codewithrahul.store.entities.Cart;
import com.codewithrahul.store.entities.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CartMapper {

    @Mapping(target = "totalPrice", expression = "java(cart.getTotalPrice())")
    CartDto toDto(Cart cart);
    @Mapping(target = "totalPrice", expression = "java(cartItem.getTotalPrice())")
    CartItemDto toDto(CartItem cartItem);
}
