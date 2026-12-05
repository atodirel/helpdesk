ALTER TABLE tickets RENAME TO client_requests;
ALTER TABLE comments RENAME COLUMN ticket_id TO client_request_id;
ALTER INDEX idx_tickets_created_by RENAME TO idx_client_requests_created_by;
ALTER INDEX idx_tickets_assigned_to RENAME TO idx_client_requests_assigned_to;
ALTER INDEX idx_tickets_status_priority RENAME TO idx_client_requests_status_priority;
ALTER TABLE client_requests RENAME CONSTRAINT tickets_status_check TO client_requests_status_check;