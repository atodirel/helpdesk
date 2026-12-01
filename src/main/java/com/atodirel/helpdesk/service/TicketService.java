package com.atodirel.helpdesk.service;

import com.atodirel.helpdesk.dto.CreateTicketRequest;
import com.atodirel.helpdesk.dto.TicketResponse;
import com.atodirel.helpdesk.dto.UpdateTicketRequest;
import com.atodirel.helpdesk.model.Ticket;
import com.atodirel.helpdesk.model.User;
import com.atodirel.helpdesk.repository.TicketRepository;
import com.atodirel.helpdesk.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

/**
 * @author atodirel
 * @since 11/30/2026
 */
@Service
@Transactional
@RequiredArgsConstructor
public class TicketService {

    private final UserRepository userRepository;
    private final TicketRepository ticketRepository;

    public TicketResponse create(CreateTicketRequest request) {
        User user = userRepository.findById(request.createdById())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found: " + request.createdById()));

        Ticket ticket = new Ticket(
                request.title(),
                request.description(),
                request.priority(),
                user);
        Ticket savedTicket = ticketRepository.saveAndFlush(ticket);
        return TicketResponse.from(savedTicket);
    }

    @Transactional(readOnly = true)
    public TicketResponse getById(UUID id) {
        Ticket ticket = findTicket(id);
        return TicketResponse.from(ticket);
    }

    @Transactional(readOnly = true)
    public List<TicketResponse> getAll() {
        return ticketRepository.findAll().stream()
                .map(TicketResponse::from)
                .toList();
    }

    public TicketResponse update(UUID ticketId, UpdateTicketRequest updateRequest) {
        Ticket updatedTicket = findTicket(ticketId);

        if (updateRequest.title() != null) {
            updatedTicket.setTitle(updateRequest.title());
        }
        if (updateRequest.description() != null) {
            updatedTicket.setDescription(updateRequest.description());
        }
        if (updateRequest.priority() != null) {
            updatedTicket.setPriority(updateRequest.priority());
        }
        return TicketResponse.from(updatedTicket);
    }

    public void delete(UUID id) {
        Ticket ticket = findTicket(id);
        ticketRepository.delete(ticket);
    }

    private Ticket findTicket(UUID id) {
        return ticketRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                "Ticket not found: " + id));
    }
}
