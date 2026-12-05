package com.atodirel.helpdesk.repository;

import com.atodirel.helpdesk.model.Priority;
import com.atodirel.helpdesk.model.ClientRequest;
import com.atodirel.helpdesk.model.RequestStatus;
import org.springframework.data.jpa.domain.Specification;

/**
 * @author atodirel
 * @since 12/5/2026
 */
public final class ClientRequestSpecifications {

    private ClientRequestSpecifications() {
    }

    public static Specification<ClientRequest> hasStatus(RequestStatus status) {
        return (root, query, cb) -> status == null ? null : cb.equal(root.get("status"), status);
    }

    public static Specification<ClientRequest> hasPriority(Priority priority) {
        return (root, query, cb) -> priority == null ? null : cb.equal(root.get("priority"), priority);
    }
}
