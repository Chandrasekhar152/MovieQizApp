package com.telugumoviequiz.telugumoviequizapp.repository;

import com.telugumoviequiz.telugumoviequizapp.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for Role entities.
 * Extends JpaRepository to provide standard CRUD operations for Role.
 * This interface allows Spring Data JPA to automatically generate
 * the necessary database queries based on method names.
 */
@Repository // Marks this interface as a Spring Data repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    /**
     * Finds a Role entity by its name.
     * Spring Data JPA will automatically implement this method.
     *
     * @param name The name of the role (e.g., "ROLE_USER", "ROLE_ADMIN").
     * @return An Optional containing the Role if found, or empty if not.
     */
    Optional<Role> findByName(String name);
}
