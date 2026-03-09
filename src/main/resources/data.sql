-- =========================
-- First Example Restaurant
-- =========================

INSERT INTO RESTAURANT (NAME, OPENING_TIME, CLOSING_TIME) VALUES
    ('Pasta Palace', '17:00:00', '21:00:00');

-- =========================
-- Tables for First Restaurant
-- =========================

INSERT INTO RESTAURANT_TABLE (NAME, RESTAURANT_ID, CAPACITY) VALUES
    ('Table 1', (SELECT id from RESTAURANT where name = 'Pasta Palace'), 2),
    ('Table 2',(SELECT id from RESTAURANT where name = 'Pasta Palace'), 2),
    ('Table 3',(SELECT id from RESTAURANT where name = 'Pasta Palace'), 4),
    ('Table 4',(SELECT id from RESTAURANT where name = 'Pasta Palace'), 6);

-- =========================
-- Bookings for First Restaurant
-- =========================
INSERT INTO BOOKING (NUMBER_OF_GUESTS, BOOKING_START, BOOKING_END, TABLE_ID)
    VALUES (2, '2026-03-01 20:00:00', '2026-03-01 22:00:00', 1);

-- =========================
-- Second Example Restaurant
-- =========================
INSERT INTO RESTAURANT (NAME, OPENING_TIME, CLOSING_TIME) VALUES
    ('Sushi Central', '12:00:00', '21:30:00');

-- =========================
-- Tables for Second Restaurant
-- =========================

INSERT INTO RESTAURANT_TABLE (NAME, RESTAURANT_ID, CAPACITY) VALUES
    ('Table 1',(SELECT id from RESTAURANT where name = 'Sushi Central'), 2),
    ('Table 2',(SELECT id from RESTAURANT where name = 'Sushi Central'), 4),
    ('Table 3',(SELECT id from RESTAURANT where name = 'Sushi Central'), 4),
    ('Table 4',(SELECT id from RESTAURANT where name = 'Sushi Central'), 8);

-- =========================
-- Third Example Restaurant
-- =========================
INSERT INTO RESTAURANT (NAME, OPENING_TIME, CLOSING_TIME) VALUES
    ('Burger Barn', '11:00:00', '21:00:00');

-- =========================
-- Tables for Third Restaurant
-- =========================

INSERT INTO RESTAURANT_TABLE (NAME, RESTAURANT_ID, CAPACITY) VALUES
    ('Table 1',(SELECT id from RESTAURANT where name = 'Burger Barn'), 2),
    ('Table 2',(SELECT id from RESTAURANT where name = 'Burger Barn'), 4),
    ('Table 3',(SELECT id from RESTAURANT where name = 'Burger Barn'), 6),
    ('Table 4',(SELECT id from RESTAURANT where name = 'Burger Barn'), 8);

