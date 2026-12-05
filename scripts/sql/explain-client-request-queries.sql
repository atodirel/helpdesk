-- Index usage on the client requests table, measured with EXPLAIN ANALYZE.
-- Data: 10,000 rows from seed-test-requests.sql (about 90% CLOSED, 2% OPEN), after ANALYZE.
-- Index: idx_client_requests_status_priority on (status, priority).

EXPLAIN ANALYZE SELECT * FROM client_requests WHERE status = 'OPEN';
-- Bitmap Index Scan on idx_client_requests_status_priority: 209 rows, 0.443 ms
-- Uses the index: OPEN is about 2% of the rows (high selectivity).

EXPLAIN ANALYZE SELECT * FROM client_requests WHERE status = 'CLOSED';
-- Seq Scan: 9,000 rows, 0.969 ms
-- No index, even though it matches the first column: CLOSED is about 90% of the rows,
-- so reading the whole table is cheaper than going through the index (low selectivity).

EXPLAIN ANALYZE SELECT * FROM client_requests WHERE status = 'OPEN' AND priority = 'HIGH';
-- Bitmap Index Scan on idx_client_requests_status_priority: 53 rows, 0.317 ms
-- Uses both columns of the index; fewest rows and the fastest of the four.

EXPLAIN ANALYZE SELECT * FROM client_requests WHERE priority = 'HIGH';
-- Seq Scan: 2,509 rows, 0.668 ms
-- Can't use the index: priority is its second column (leftmost-prefix rule).

-- Note: all four run in under 1 ms at 10,000 rows. The point is which plan
-- PostgreSQL chooses; the time difference only matters at millions of rows.