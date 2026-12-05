package com.atodirel.helpdesk.dto;

import com.atodirel.helpdesk.model.RequestStatus;
import jakarta.validation.constraints.NotNull;

/**
 * @author atodirel
 * @since 12/5/2026
 */
public record UpdateRequestStatusDto(@NotNull RequestStatus status) {
}
