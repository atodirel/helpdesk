package com.atodirel.helpdesk.repository;

import com.atodirel.helpdesk.model.Priority;
import com.atodirel.helpdesk.model.Ticket;
import com.atodirel.helpdesk.model.TicketStatus;
import org.springframework.data.jpa.domain.Specification;

/**
 * @author atodirel
 * @since 12/5/2026
 */
public final class TicketSpecifications {

    private TicketSpecifications() {
    }

    public static Specification<Ticket> hasStatus(TicketStatus status) {
        return (root, query, cb) -> status == null ? null : cb.equal(root.get("status"), status);
    }

    public static Specification<Ticket> hasPriority(Priority priority) {
        return (root, query, cb) -> priority == null ? null : cb.equal(root.get("priority"), priority);
    }
}
