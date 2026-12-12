-- ============================================================
-- Hostel Complaint Management System - Schema
-- ============================================================

CREATE TABLE IF NOT EXISTS students (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    register_number VARCHAR(50)  NOT NULL UNIQUE,
    student_name    VARCHAR(100) NOT NULL,
    room_number     VARCHAR(20)  NOT NULL,
    password        VARCHAR(255) NOT NULL,
    role            VARCHAR(20)  NOT NULL DEFAULT 'STUDENT',
    created_at      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS maintenance_staff (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    staff_id     VARCHAR(50)  NOT NULL UNIQUE,
    staff_name   VARCHAR(100) NOT NULL,
    category     VARCHAR(50)  NOT NULL,
    password     VARCHAR(255) NOT NULL,
    role         VARCHAR(20)  NOT NULL DEFAULT 'STAFF',
    created_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS admin_users (
    id       BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50)  NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    name     VARCHAR(100) NOT NULL,
    role     VARCHAR(20)  NOT NULL DEFAULT 'ADMIN'
);

CREATE TABLE IF NOT EXISTS complaints (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id     BIGINT       NOT NULL,
    staff_id       BIGINT,
    category       VARCHAR(50)  NOT NULL,
    description    TEXT         NOT NULL,
    priority       VARCHAR(20)  NOT NULL,
    status         VARCHAR(30)  NOT NULL DEFAULT 'Assigned',
    submitted_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_complaint_student FOREIGN KEY (student_id) REFERENCES students(id),
    CONSTRAINT fk_complaint_staff   FOREIGN KEY (staff_id)   REFERENCES maintenance_staff(id)
);
