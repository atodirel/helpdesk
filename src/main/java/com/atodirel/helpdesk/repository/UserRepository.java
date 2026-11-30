package com.atodirel.helpdesk.repository;

import com.atodirel.helpdesk.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * @author atodirel
 * @since 11/30/2026
 */
public interface UserRepository extends JpaRepository<User, UUID> {
}
