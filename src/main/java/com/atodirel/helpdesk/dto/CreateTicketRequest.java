package com.atodirel.helpdesk.dto;

import com.atodirel.helpdesk.model.Priority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

/**
 * @author atodirel
 * @since 11/30/2026
 */
public record CreateTicketRequest(
        @NotBlank @Size(max = 255) String title,
        @NotBlank String description,
        @NotNull Priority priority,
        @NotNull UUID createdById) {
}
