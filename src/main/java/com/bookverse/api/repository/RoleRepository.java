package com.bookverse.api.repository;

import com.bookverse.api.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    // Spring Data JPA automatically writes the SQL query for this just based on the method name!
    Optional<Role> findByName(String name);
}