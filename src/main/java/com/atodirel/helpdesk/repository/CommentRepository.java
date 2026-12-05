package com.atodirel.helpdesk.repository;

import com.atodirel.helpdesk.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

/**
 * @author atodirel
 * @since 11/30/2026
 */
public interface CommentRepository extends JpaRepository<Comment, UUID> {

    List<Comment> findByClientRequestIdOrderByCreatedAtAsc(UUID clientRequestId);
}
