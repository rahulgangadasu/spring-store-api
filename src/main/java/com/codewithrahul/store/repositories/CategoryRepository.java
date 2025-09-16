package com.codewithrahul.store.repositories;

import com.codewithrahul.store.entities.Category;
import org.springframework.data.repository.CrudRepository;

public interface CategoryRepository extends CrudRepository<Category, Byte> {
}