-- =========================
-- Restaurants
-- =========================

INSERT INTO restaurant (ID, NAME, OPENING_TIME, CLOSING_TIME) VALUES
    (1, 'Pasta Palace', '17:00:00', '23:00:00'),
    (2, 'Sushi Central', '12:00:00', '22:00:00'),
    (3, 'Burger Barn', '11:00:00', '21:00:00');

-- =========================
-- Tables for First Restaurant
-- =========================

INSERT INTO RESTAURANT_TABLE (ID, RESTAURANT_ID, CAPACITY) VALUES
    (1, 1, 2),
    (2, 1, 2),
    (3, 1, 4),
    (4, 1, 6);

-- =========================
-- Tables for Second Restaurant
-- =========================

INSERT INTO RESTAURANT_TABLE (ID, RESTAURANT_ID, CAPACITY) VALUES
    (5, 2, 2),
    (6, 2, 4),
    (7, 2, 4),
    (8, 2, 8);

-- =========================
-- Tables for Third Restaurant
-- =========================

INSERT INTO RESTAURANT_TABLE (ID, RESTAURANT_ID, CAPACITY) VALUES
    (9, 3, 2),
    (10, 3, 4),
    (11, 3, 6),
    (12, 3, 8);

