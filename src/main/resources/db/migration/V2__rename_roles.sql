ALTER TABLE users DROP CONSTRAINT users_role_check;

UPDATE users SET role = 'CLIENT' WHERE role = 'USER';
UPDATE users SET role = 'STAFF' WHERE role = 'AGENT';

ALTER TABLE users ADD CONSTRAINT users_role_check
    CHECK (role IN ('CLIENT', 'STAFF', 'ADMIN'));