package com.atodirel.helpdesk.dto;

import com.atodirel.helpdesk.model.TicketStatus;
import jakarta.validation.constraints.NotNull;

/**
 * @author atodirel
 * @since 12/5/2026
 */
public record UpdateTicketStatusRequest(@NotNull TicketStatus status) {
}
