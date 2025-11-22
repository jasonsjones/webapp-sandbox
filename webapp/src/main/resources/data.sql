--
-- SQL file to seed 5 users into the 'users' table.
--
-- Ensure the 'users' table exists with 'first_name', 'last_name', and 'email' columns.
-- Example table creation (if needed):
-- CREATE TABLE users (
--    id INT AUTO_INCREMENT PRIMARY KEY,
--    first_name VARCHAR(255) NOT NULL,
--    last_name VARCHAR(255) NOT NULL,
--    email VARCHAR(255) UNIQUE NOT NULL,
--    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
-- );

-- Corrected original INSERT statement:
INSERT INTO users (first_name, last_name, email) VALUES ('John', 'Woo', 'john.woo@example.com');

-- Additional INSERT statements for 4 more users:
INSERT INTO users (first_name, last_name, email) VALUES ('Josh', 'Long', 'josh.long@example.com');
INSERT INTO users (first_name, last_name, email) VALUES ('Jeff', 'Dean', 'jeff.dean@example.com');
INSERT INTO users (first_name, last_name, email) VALUES ('Alice', 'Smith', 'alice.smith@example.com');
INSERT INTO users (first_name, last_name, email) VALUES ('Bob', 'Johnson', 'bob.johnson@example.com');