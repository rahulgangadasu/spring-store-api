package com.codewithrahul.store.repositories;

import com.codewithrahul.store.entities.Address;
import org.springframework.data.repository.CrudRepository;

public interface AddressRepository extends CrudRepository<Address, Long> {
}