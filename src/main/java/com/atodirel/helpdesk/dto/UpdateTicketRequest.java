package com.atodirel.helpdesk.dto;

import com.atodirel.helpdesk.model.Priority;
import jakarta.validation.constraints.Size;

/**
 * @author atodirel
 * @since 11/30/2026
 */
public record UpdateTicketRequest(
        @Size(min = 1, max = 255) String title,
        @Size(min = 1) String description,
        Priority priority) {
}
