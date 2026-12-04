CREATE DATABASE IF NOT EXISTS shubh_labh_alerts CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE shubh_labh_alerts;
CREATE TABLE IF NOT EXISTS alerts_app_state (
 state_key VARCHAR(80) PRIMARY KEY,
 payload LONGTEXT NOT NULL,
 updated_at DATETIME(6)
);
-- The app inserts/updates the main state row through PUT /api/state.
