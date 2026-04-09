-- ============================================================
-- WorkshopHub Database Initialization Script
-- Run this ONCE before starting the Spring Boot application
-- ============================================================

CREATE DATABASE IF NOT EXISTS workshophub_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE workshophub_db;

-- The tables are auto-created by Spring Boot (ddl-auto=update)
-- This script just ensures the database exists.

-- ── Optional: create a dedicated DB user (recommended) ──────
-- CREATE USER IF NOT EXISTS 'workshopuser'@'localhost' IDENTIFIED BY 'workshop_pass_123';
-- GRANT ALL PRIVILEGES ON workshophub_db.* TO 'workshopuser'@'localhost';
-- FLUSH PRIVILEGES;

-- ── If you want to reset and re-seed, run: ──────────────────
-- DROP DATABASE IF EXISTS workshophub_db;
-- Then restart the Spring Boot app — DataSeeder will repopulate.
