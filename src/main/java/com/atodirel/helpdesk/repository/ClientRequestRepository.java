package com.atodirel.helpdesk.repository;

import com.atodirel.helpdesk.model.ClientRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

/**
 * @author atodirel
 * @since 11/30/2026
 */
public interface ClientRequestRepository extends JpaRepository<ClientRequest, UUID>, JpaSpecificationExecutor<ClientRequest> {
}
