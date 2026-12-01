package com.atodirel.helpdesk.dto;

import com.atodirel.helpdesk.model.Priority;
import com.atodirel.helpdesk.model.Ticket;
import com.atodirel.helpdesk.model.TicketStatus;

import java.time.Instant;
import java.util.UUID;

/**
 * @author atodirel
 * @since 11/30/2026
 */
public record TicketResponse(
        UUID id,
        String title,
        String description,
        Priority priority,
        String category,
        TicketStatus status,
        UserSummary createdBy,
        UserSummary assignedTo,
        Instant createdAt,
        Instant updatedAt) {

    public static TicketResponse from(Ticket ticket) {
        return new TicketResponse(
                ticket.getId(),
                ticket.getTitle(),
                ticket.getDescription(),
                ticket.getPriority(),
                ticket.getCategory(),
                ticket.getStatus(),
                UserSummary.from(ticket.getCreatedBy()),
                ticket.getAssignedTo() == null ? null : UserSummary.from(ticket.getAssignedTo()),
                ticket.getCreatedAt(),
                ticket.getUpdatedAt()
        );
    }

}
