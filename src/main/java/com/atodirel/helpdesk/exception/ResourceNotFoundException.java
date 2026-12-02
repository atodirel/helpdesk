package com.atodirel.helpdesk.exception;

import java.util.UUID;

/**
 * @author atodirel
 * @since 12/2/2026
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String resource, UUID id) {
        super(resource + " with id: " + id + " not found");
    }

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
