INSERT INTO tickets (id, title, description, status, priority, created_by)
SELECT
    gen_random_uuid(),
    'Test ticket ' || n,
    'Generated for EXPLAIN tests',
    CASE
        WHEN n % 50 = 0 THEN 'OPEN'
        WHEN n % 20 = 0 THEN 'IN_PROGRESS'
        WHEN n % 10 = 0 THEN 'RESOLVED'
        ELSE 'CLOSED'
        END,
    (ARRAY['LOW', 'MEDIUM', 'HIGH', 'URGENT'])[1 + floor(random() * 4)::int],
    (SELECT id FROM users WHERE email = 'user@helpdesk.local')
FROM generate_series(1, 10000) AS n;

ANALYZE tickets;