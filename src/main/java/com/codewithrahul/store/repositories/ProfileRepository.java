package com.codewithrahul.store.repositories;

import com.codewithrahul.store.entities.Profile;
import org.springframework.data.repository.CrudRepository;

public interface ProfileRepository extends CrudRepository<Profile, Long> {
}