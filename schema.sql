-- ==============================================
-- GYM MANAGEMENT SYSTEM - DATABASE SCHEMA
-- Database Engine: SQLite (file: gym.db)
-- ==============================================
-- WHY SQLite?
-- 1. Serverless - no installation or configuration needed
-- 2. File-based - entire DB is a single portable file
-- 3. Zero-configuration - just works with JDBC driver
-- 4. Perfect for desktop applications and academic demos
-- ==============================================

-- Enable foreign key support (SQLite requires explicit enabling)
PRAGMA foreign_keys = ON;

-- =====================
-- Users table (Authentication)
-- =====================
CREATE TABLE IF NOT EXISTS users (
    id       INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT    NOT NULL UNIQUE,
    password TEXT    NOT NULL,
    role     TEXT    NOT NULL DEFAULT 'admin'
);

-- =====================
-- Trainers table
-- =====================
CREATE TABLE IF NOT EXISTS trainers (
    id             INTEGER PRIMARY KEY AUTOINCREMENT,
    name           TEXT    NOT NULL,
    specialization TEXT    NOT NULL,
    phone          TEXT    NOT NULL
);

-- =====================
-- Membership Plans table
-- =====================
CREATE TABLE IF NOT EXISTS membership_plans (
    id       INTEGER PRIMARY KEY AUTOINCREMENT,
    name     TEXT    NOT NULL,
    duration INTEGER NOT NULL,   -- duration in days
    price    REAL    NOT NULL
);

-- =====================
-- Members table
-- Foreign Keys: plan_id → membership_plans, trainer_id → trainers
-- =====================
CREATE TABLE IF NOT EXISTS members (
    id         INTEGER PRIMARY KEY AUTOINCREMENT,
    name       TEXT    NOT NULL,
    age        INTEGER NOT NULL,
    phone      TEXT    NOT NULL,
    email      TEXT    NOT NULL,
    plan_id    INTEGER,
    trainer_id INTEGER,
    join_date  TEXT    NOT NULL DEFAULT (date('now')),
    FOREIGN KEY (plan_id)    REFERENCES membership_plans(id),
    FOREIGN KEY (trainer_id) REFERENCES trainers(id)
);

-- =====================
-- Attendance table
-- Foreign Key: member_id → members
-- =====================
CREATE TABLE IF NOT EXISTS attendance (
    id        INTEGER PRIMARY KEY AUTOINCREMENT,
    member_id INTEGER NOT NULL,
    date      TEXT    NOT NULL,
    status    TEXT    NOT NULL CHECK(status IN ('Present', 'Absent')),
    FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE
);

-- =====================
-- Payments table
-- Foreign Key: member_id → members
-- =====================
CREATE TABLE IF NOT EXISTS payments (
    id        INTEGER PRIMARY KEY AUTOINCREMENT,
    member_id INTEGER NOT NULL,
    amount    REAL    NOT NULL,
    date      TEXT    NOT NULL,
    status    TEXT    NOT NULL CHECK(status IN ('Paid', 'Pending')),
    FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE
);

-- =====================
-- DEFAULT DATA
-- =====================

-- Default admin user (username: admin, password: admin123)
INSERT OR IGNORE INTO users (username, password, role) VALUES ('admin', 'admin123', 'admin');

-- Sample Trainers
INSERT OR IGNORE INTO trainers (id, name, specialization, phone)
VALUES
    (1, 'John Smith',    'Weight Training', '9876543210'),
    (2, 'Sarah Johnson', 'Yoga',            '9876543211'),
    (3, 'Mike Wilson',   'Cardio',          '9876543212');

-- Sample Membership Plans
INSERT OR IGNORE INTO membership_plans (id, name, duration, price)
VALUES
    (1, 'Monthly',   30,  1000.00),
    (2, 'Quarterly', 90,  2500.00),
    (3, 'Yearly',    365, 8000.00);

-- Sample Members
INSERT OR IGNORE INTO members (id, name, age, phone, email, plan_id, trainer_id, join_date)
VALUES
    (1, 'Rahul Kumar',  25, '9123456780', 'rahul@email.com', 1, 1, '2024-01-15'),
    (2, 'Priya Sharma', 28, '9123456781', 'priya@email.com', 2, 2, '2024-02-01'),
    (3, 'Amit Patel',   30, '9123456782', 'amit@email.com',  3, 3, '2024-03-10');

-- Sample Payments
INSERT OR IGNORE INTO payments (id, member_id, amount, date, status)
VALUES
    (1, 1, 1000.00, '2024-01-15', 'Paid'),
    (2, 2, 2500.00, '2024-02-01', 'Paid'),
    (3, 3, 8000.00, '2024-03-10', 'Pending');

-- Sample Attendance
INSERT OR IGNORE INTO attendance (id, member_id, date, status)
VALUES
    (1, 1, '2024-04-01', 'Present'),
    (2, 2, '2024-04-01', 'Present'),
    (3, 3, '2024-04-01', 'Absent');
