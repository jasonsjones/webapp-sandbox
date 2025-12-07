--
-- SQL file to seed 5 users into the 'users' table.
--

-- 1. Insert John Woo
INSERT INTO user_ (first_name, last_name, email) VALUES ('John', 'Woo', 'john.woo@example.com');

-- Retrieve John Woo's ID and insert authentication info
INSERT INTO authentication_info (user_id, password_hash)
SELECT id, 'seed-default-password' FROM user_ WHERE email = 'john.woo@example.com';

---

-- 2. Insert Josh Long
INSERT INTO user_ (first_name, last_name, email) VALUES ('Josh', 'Long', 'josh.long@example.com');

-- Retrieve Josh Long's ID and insert authentication info
INSERT INTO authentication_info (user_id, password_hash)
SELECT id, 'seed-default-password' FROM user_ WHERE email = 'josh.long@example.com';

---

-- 3. Insert Jeff Dean
INSERT INTO user_ (first_name, last_name, email) VALUES ('Jeff', 'Dean', 'jeff.dean@example.com');

-- Retrieve Jeff Dean's ID and insert authentication info
INSERT INTO authentication_info (user_id, password_hash)
SELECT id, 'seed-default-password' FROM user_ WHERE email = 'jeff.dean@example.com';

---

-- 4. Insert Alice Smith
INSERT INTO user_ (first_name, last_name, email) VALUES ('Alice', 'Smith', 'alice.smith@example.com');

-- Retrieve Alice Smith's ID and insert authentication info
INSERT INTO authentication_info (user_id, password_hash)
SELECT id, 'seed-default-password' FROM user_ WHERE email = 'alice.smith@example.com';

---

-- 5. Insert Bob Johnson
INSERT INTO user_ (first_name, last_name, email) VALUES ('Bob', 'Johnson', 'bob.johnson@example.com');

-- Retrieve Bob Johnson's ID and insert authentication info
INSERT INTO authentication_info (user_id, password_hash)
SELECT id, 'seed-default-password' FROM user_ WHERE email = 'bob.johnson@example.com';