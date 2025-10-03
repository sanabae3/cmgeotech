-- =========================================
-- V1 baseline schema for ged_gnt (Flyway)
-- NOTE: No CREATE DATABASE / USE / CREATE USER here.
-- =========================================

-- -------------------------
-- Users & Roles
-- -------------------------
CREATE TABLE IF NOT EXISTS users (
                                     user_id        INT AUTO_INCREMENT PRIMARY KEY,
                                     username       VARCHAR(50)  NOT NULL UNIQUE,
    email          VARCHAR(255) NOT NULL UNIQUE,
    password_hash  VARCHAR(255) NOT NULL,
    full_name      VARCHAR(255),
    is_active      BOOLEAN NOT NULL DEFAULT TRUE,
    created_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
    ) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS roles (
                                     role_id    INT AUTO_INCREMENT PRIMARY KEY,
                                     role_name  VARCHAR(50) NOT NULL UNIQUE
    ) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS user_roles (
                                          user_id INT NOT NULL,
                                          role_id INT NOT NULL,
                                          PRIMARY KEY (user_id, role_id),
    CONSTRAINT fk_user_roles_user FOREIGN KEY (user_id) REFERENCES users(user_id),
    CONSTRAINT fk_user_roles_role FOREIGN KEY (role_id) REFERENCES roles(role_id)
    ) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS refresh_tokens (
                                              token_id   BIGINT AUTO_INCREMENT PRIMARY KEY,
                                              user_id    INT NOT NULL,
                                              token      VARCHAR(255) NOT NULL UNIQUE,
    expires_at DATETIME NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_refresh_tokens_user FOREIGN KEY (user_id) REFERENCES users(user_id)
    ) ENGINE=InnoDB;

-- -------------------------
-- Reference / Lookups
-- -------------------------
CREATE TABLE IF NOT EXISTS projects (
                                        project_id   INT AUTO_INCREMENT PRIMARY KEY,
                                        project_code VARCHAR(50) UNIQUE,
    project_name VARCHAR(255),
    client_name  VARCHAR(255),
    created_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    ) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS locations (
                                         location_id INT AUTO_INCREMENT PRIMARY KEY,
                                         project_id  INT NULL,
                                         site_code   VARCHAR(50),
    site_name   VARCHAR(255),
    CONSTRAINT fk_locations_project FOREIGN KEY (project_id) REFERENCES projects(project_id)
    ) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS methods (
                                       method_id   INT AUTO_INCREMENT PRIMARY KEY,
                                       method_code VARCHAR(50) UNIQUE,
    description VARCHAR(255)
    ) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS materials (
                                         material_id   INT AUTO_INCREMENT PRIMARY KEY,
                                         material_code VARCHAR(50) UNIQUE,
    material_name VARCHAR(255),
    description   TEXT
    ) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS technicians (
                                           technician_id INT AUTO_INCREMENT PRIMARY KEY,
                                           tech_code     VARCHAR(50) UNIQUE,
    full_name     VARCHAR(255),
    email         VARCHAR(255),
    user_id       INT NULL,
    CONSTRAINT fk_technicians_user FOREIGN KEY (user_id) REFERENCES users(user_id)
    ) ENGINE=InnoDB;

-- -------------------------
-- Operational entities
-- -------------------------
CREATE TABLE IF NOT EXISTS samples (
                                       sample_id        INT AUTO_INCREMENT PRIMARY KEY,
                                       sample_code      VARCHAR(100) UNIQUE,
    project_id       INT NULL,
    location_id      INT NULL,
    material_id      INT NULL,
    sampling_date    DATE NULL,
    received_date    DATE NULL,
    moisture_content DECIMAL(6,3) NULL,
    remarks          TEXT,
    created_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_samples_project  FOREIGN KEY (project_id)  REFERENCES projects(project_id),
    CONSTRAINT fk_samples_location FOREIGN KEY (location_id) REFERENCES locations(location_id),
    CONSTRAINT fk_samples_material FOREIGN KEY (material_id) REFERENCES materials(material_id)
    ) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS tests_gnt (
                                         test_id          INT AUTO_INCREMENT PRIMARY KEY,
                                         sample_id        INT NOT NULL,
                                         method_id        INT NULL,
                                         technician_id    INT NULL,
                                         test_code        VARCHAR(100) UNIQUE,
    test_date        DATE NULL,
    oven_dry_mass_g  DECIMAL(10,3) NULL,
    tare_mass_g      DECIMAL(10,3) NULL,
    total_mass_g     DECIMAL(10,3) NULL,
    entry_mode       ENUM('CUMULATIVE','RETAINED') NOT NULL DEFAULT 'CUMULATIVE',
    remarks          TEXT,
    created_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_tests_gnt_sample     FOREIGN KEY (sample_id)     REFERENCES samples(sample_id),
    CONSTRAINT fk_tests_gnt_method     FOREIGN KEY (method_id)     REFERENCES methods(method_id),
    CONSTRAINT fk_tests_gnt_technician FOREIGN KEY (technician_id) REFERENCES technicians(technician_id)
    ) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS sieves (
                                      sieve_id          INT AUTO_INCREMENT PRIMARY KEY,
                                      aperture_mm       DECIMAL(8,3) NULL,
    mesh_designation  VARCHAR(50),
    UNIQUE KEY uq_sieves_aperture_mesh (aperture_mm, mesh_designation)
    ) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS tests_gnt_results (
                                                 test_result_id        INT AUTO_INCREMENT PRIMARY KEY,
                                                 test_id               INT NOT NULL,
                                                 sieve_id              INT NOT NULL,
                                                 mass_retained_g       DECIMAL(10,3) NULL,
    cum_mass_retained_g   DECIMAL(10,3) NULL,
    percent_retained      DECIMAL(6,3) NULL,
    percent_passing       DECIMAL(6,3) NULL,
    created_at            TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at            TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_gnt_results_test  FOREIGN KEY (test_id) REFERENCES tests_gnt(test_id),
    CONSTRAINT fk_gnt_results_sieve FOREIGN KEY (sieve_id) REFERENCES sieves(sieve_id),
    UNIQUE KEY uq_gnt_results_test_sieve (test_id, sieve_id)
    ) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS tests_gnt_summary (
                                                 test_id       INT PRIMARY KEY,
                                                 d10_mm        DECIMAL(8,3) NULL,
    d30_mm        DECIMAL(8,3) NULL,
    d60_mm        DECIMAL(8,3) NULL,
    cu            DECIMAL(8,3) NULL,
    cc            DECIMAL(8,3) NULL,
    fines_percent DECIMAL(6,3) NULL,
    created_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_gnt_summary_test FOREIGN KEY (test_id) REFERENCES tests_gnt(test_id)
    ) ENGINE=InnoDB;

-- Helpful indexes
CREATE INDEX IF NOT EXISTS ix_locations_project    ON locations(project_id);
CREATE INDEX IF NOT EXISTS ix_samples_project      ON samples(project_id);
CREATE INDEX IF NOT EXISTS ix_samples_location     ON samples(location_id);
CREATE INDEX IF NOT EXISTS ix_samples_material     ON samples(material_id);
CREATE INDEX IF NOT EXISTS ix_tests_gnt_sample     ON tests_gnt(sample_id);
CREATE INDEX IF NOT EXISTS ix_tests_gnt_method     ON tests_gnt(method_id);
CREATE INDEX IF NOT EXISTS ix_tests_gnt_technician ON tests_gnt(technician_id);
CREATE INDEX IF NOT EXISTS ix_results_test         ON tests_gnt_results(test_id);
CREATE INDEX IF NOT EXISTS ix_results_sieve        ON tests_gnt_results(sieve_id);

-- Column mappings
CREATE TABLE IF NOT EXISTS column_mappings (
                                               mapping_id        INT AUTO_INCREMENT PRIMARY KEY,
                                               excel_sheet       VARCHAR(100) NOT NULL,
    excel_column      VARCHAR(255) NOT NULL,
    db_table          VARCHAR(100) NOT NULL,
    db_column         VARCHAR(100) NOT NULL,
    transform_notes   VARCHAR(500) NULL,
    is_lookup         TINYINT(1) NOT NULL DEFAULT 0,
    is_computed       TINYINT(1) NOT NULL DEFAULT 0,
    is_required       TINYINT(1) NOT NULL DEFAULT 0,
    UNIQUE KEY uq_sheet_col (excel_sheet, excel_column)
    ) ENGINE=InnoDB;

-- Seed mappings (idempotent pattern)
INSERT INTO column_mappings
(excel_sheet, excel_column, db_table, db_column, transform_notes, is_lookup, is_computed, is_required)
VALUES
    ('AG GNT','Tamis (mm)',               'sieves',            'aperture_mm',         'Match or create sieve; join by aperture_mm (mm).', 1, 0, 1),
    ('AG GNT','Poids Cumulé (g)',         'tests_gnt_results', 'cum_mass_retained_g', 'If entry_mode=CUMULATIVE; compute retained as diff.', 0, 0, 1),
    ('AG GNT','Poids Retenu (g)',         'tests_gnt_results', 'mass_retained_g',     'If entry_mode=RETAINED; compute cumulative by sum.', 0, 0, 0),
    ('AG GNT','Refus Cumulé %',           'tests_gnt_results', 'percent_retained',    'System-calculated from masses.',                     0, 1, 0),
    ('AG GNT','Tamisat Cumulé %',         'tests_gnt_results', 'percent_passing',     'System-calculated: 100 - cum%retained.',            0, 1, 0),
    ('AG GNT','Masse totale (g)',         'tests_gnt',         'total_mass_g',        'Should ≈ last cumulative mass; tolerance check.',   0, 0, 1),
    ('AG GNT','Masse sèche (g)',          'tests_gnt',         'oven_dry_mass_g',     'Optional.',                                         0, 0, 0),
    ('AG GNT','Tare (g)',                 'tests_gnt',         'tare_mass_g',         'Optional.',                                         0, 0, 0),
    ('AG GNT','Date essai',               'tests_gnt',         'test_date',           'Parse to DATE (day-first allowed).',                0, 0, 0),
    ('AG GNT','Technicien',               'technicians',       'full_name',           'Lookup/create technician; store FK in tests_gnt.',  1, 0, 0),
    ('AG GNT','Méthode / Norme',          'methods',           'method_code',         'e.g., NF P 94-056; lookup/create.',                 1, 0, 0),
    ('AG GNT','Projet',                   'projects',          'project_name',        'Lookup/create project; optional code mapping.',     1, 0, 0),
    ('AG GNT','Code Projet',              'projects',          'project_code',        'If present, map to project_code.',                  1, 0, 0),
    ('AG GNT','Localisation / Site',      'locations',         'site_name',           'Lookup/create location under project.',             1, 0, 0),
    ('AG GNT','Matériau',                 'materials',         'material_name',       'Lookup/create material.',                           1, 0, 0),
    ('AG GNT','Code Échantillon',         'samples',           'sample_code',         'If absent, app auto-generates.',                    0, 0, 0),
    ('AG GNT','Date prélèvement',         'samples',           'sampling_date',       'Parse to DATE.',                                    0, 0, 0),
    ('AG GNT','Date réception',           'samples',           'received_date',       'Parse to DATE.',                                    0, 0, 0),
    ('AG GNT','Observation',              'tests_gnt',         'remarks',             'Free text.',                                        0, 0, 0)
    ON DUPLICATE KEY UPDATE
                         transform_notes = VALUES(transform_notes);
