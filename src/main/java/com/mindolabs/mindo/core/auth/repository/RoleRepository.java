package com.mindolabs.mindo.core.auth.repository;

import com.mindolabs.mindo.core.auth.model.Role;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends MongoRepository<Role, String> {
}
