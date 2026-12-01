package com.atodirel.helpdesk.controller;

import com.atodirel.helpdesk.dto.CreateTicketRequest;
import com.atodirel.helpdesk.dto.TicketResponse;
import com.atodirel.helpdesk.dto.UpdateTicketRequest;
import com.atodirel.helpdesk.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

/**
 * @author atodirel
 * @since 12/1/2026
 */
@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
@Valid
public class TicketController {

    private final TicketService ticketService;

    @GetMapping("/{id}")
    public TicketResponse getById(@PathVariable UUID id) {
        return ticketService.getById(id);
    }

    @GetMapping
    public List<TicketResponse> getAll() {
        return ticketService.getAll();
    }

    @PostMapping
    public ResponseEntity<TicketResponse> createTicket(@Valid @RequestBody CreateTicketRequest request) {
        TicketResponse createdTicketResponse = ticketService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdTicketResponse.id())
                .toUri();
        return ResponseEntity.created(location).body(createdTicketResponse);
    }

    @PatchMapping("/{id}")
    public TicketResponse updateTicket(@PathVariable UUID id, @Valid @RequestBody UpdateTicketRequest updateRequest) {
        return ticketService.update(id, updateRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTicket(@PathVariable UUID id) {
        ticketService.delete(id);
    }
}
