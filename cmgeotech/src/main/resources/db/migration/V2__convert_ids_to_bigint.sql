-- Upgrade all PK / FK IDs from INT -> BIGINT (for Java Long)
-- Assumes V1 created tables with INT ids exactly as in your original script.

SET @OLD_FOREIGN_KEY_CHECKS := @@FOREIGN_KEY_CHECKS;
SET FOREIGN_KEY_CHECKS = 0;

-- -----------------------------
-- 1) Drop foreign keys (children first)
-- -----------------------------

-- user_roles -> users, roles
ALTER TABLE user_roles DROP FOREIGN KEY fk_user_roles_user;
ALTER TABLE user_roles DROP FOREIGN KEY fk_user_roles_role;

-- refresh_tokens -> users
ALTER TABLE refresh_tokens DROP FOREIGN KEY fk_refresh_tokens_user;

-- locations -> projects
ALTER TABLE locations DROP FOREIGN KEY fk_locations_project;

-- technicians -> users
ALTER TABLE technicians DROP FOREIGN KEY fk_technicians_user;

-- samples -> projects, locations, materials
ALTER TABLE samples DROP FOREIGN KEY fk_samples_project;
ALTER TABLE samples DROP FOREIGN KEY fk_samples_location;
ALTER TABLE samples DROP FOREIGN KEY fk_samples_material;

-- tests_gnt -> samples, methods, technicians
ALTER TABLE tests_gnt DROP FOREIGN KEY fk_tests_gnt_sample;
ALTER TABLE tests_gnt DROP FOREIGN KEY fk_tests_gnt_method;
ALTER TABLE tests_gnt DROP FOREIGN KEY fk_tests_gnt_technician;

-- tests_gnt_results -> tests_gnt, sieves
ALTER TABLE tests_gnt_results DROP FOREIGN KEY fk_gnt_results_test;
ALTER TABLE tests_gnt_results DROP FOREIGN KEY fk_gnt_results_sieve;

-- tests_gnt_summary -> tests_gnt
ALTER TABLE tests_gnt_summary DROP FOREIGN KEY fk_gnt_summary_test;

-- todos -> users
ALTER TABLE todos DROP FOREIGN KEY fk_todos_user;

-- -----------------------------
-- 2) Alter PRIMARY KEY columns to BIGINT
-- -----------------------------

ALTER TABLE users           MODIFY user_id        BIGINT NOT NULL AUTO_INCREMENT;
ALTER TABLE roles           MODIFY role_id        BIGINT NOT NULL AUTO_INCREMENT;
ALTER TABLE refresh_tokens  MODIFY token_id       BIGINT NOT NULL AUTO_INCREMENT;

ALTER TABLE projects        MODIFY project_id     BIGINT NOT NULL AUTO_INCREMENT;
ALTER TABLE locations       MODIFY location_id    BIGINT NOT NULL AUTO_INCREMENT;
ALTER TABLE methods         MODIFY method_id      BIGINT NOT NULL AUTO_INCREMENT;
ALTER TABLE materials       MODIFY material_id    BIGINT NOT NULL AUTO_INCREMENT;
ALTER TABLE technicians     MODIFY technician_id  BIGINT NOT NULL AUTO_INCREMENT;

ALTER TABLE samples         MODIFY sample_id      BIGINT NOT NULL AUTO_INCREMENT;
ALTER TABLE tests_gnt       MODIFY test_id        BIGINT NOT NULL AUTO_INCREMENT;
ALTER TABLE sieves          MODIFY sieve_id       BIGINT NOT NULL AUTO_INCREMENT;
ALTER TABLE tests_gnt_results
    MODIFY test_result_id BIGINT NOT NULL AUTO_INCREMENT;

-- tests_gnt_summary uses test_id as PK (no AUTO_INCREMENT)
ALTER TABLE tests_gnt_summary
    MODIFY test_id BIGINT NOT NULL;

ALTER TABLE todos           MODIFY todo_id        BIGINT NOT NULL AUTO_INCREMENT;

ALTER TABLE column_mappings MODIFY mapping_id     BIGINT NOT NULL AUTO_INCREMENT;

-- -----------------------------
-- 3) Alter FOREIGN KEY columns to BIGINT
-- -----------------------------

ALTER TABLE user_roles          MODIFY user_id       BIGINT NOT NULL;
ALTER TABLE user_roles          MODIFY role_id       BIGINT NOT NULL;

ALTER TABLE refresh_tokens      MODIFY user_id       BIGINT NOT NULL;

ALTER TABLE locations           MODIFY project_id    BIGINT NULL;

ALTER TABLE technicians         MODIFY user_id       BIGINT NULL;

ALTER TABLE samples             MODIFY project_id    BIGINT NULL;
ALTER TABLE samples             MODIFY location_id   BIGINT NULL;
ALTER TABLE samples             MODIFY material_id   BIGINT NULL;

ALTER TABLE tests_gnt           MODIFY sample_id     BIGINT NOT NULL;
ALTER TABLE tests_gnt           MODIFY method_id     BIGINT NULL;
ALTER TABLE tests_gnt           MODIFY technician_id BIGINT NULL;

ALTER TABLE tests_gnt_results   MODIFY test_id       BIGINT NOT NULL;
ALTER TABLE tests_gnt_results   MODIFY sieve_id      BIGINT NOT NULL;

ALTER TABLE tests_gnt_summary   MODIFY test_id       BIGINT NOT NULL;

ALTER TABLE todos               MODIFY user_id       BIGINT NOT NULL;

-- -----------------------------
-- 4) Recreate foreign keys
-- -----------------------------

ALTER TABLE user_roles
    ADD CONSTRAINT fk_user_roles_user
        FOREIGN KEY (user_id) REFERENCES users(user_id),
  ADD CONSTRAINT fk_user_roles_role
    FOREIGN KEY (role_id) REFERENCES roles(role_id);

ALTER TABLE refresh_tokens
    ADD CONSTRAINT fk_refresh_tokens_user
        FOREIGN KEY (user_id) REFERENCES users(user_id);

ALTER TABLE locations
    ADD CONSTRAINT fk_locations_project
        FOREIGN KEY (project_id) REFERENCES projects(project_id);

ALTER TABLE technicians
    ADD CONSTRAINT fk_technicians_user
        FOREIGN KEY (user_id) REFERENCES users(user_id);

ALTER TABLE samples
    ADD CONSTRAINT fk_samples_project
        FOREIGN KEY (project_id) REFERENCES projects(project_id),
  ADD CONSTRAINT fk_samples_location
    FOREIGN KEY (location_id) REFERENCES locations(location_id),
  ADD CONSTRAINT fk_samples_material
    FOREIGN KEY (material_id) REFERENCES materials(material_id);

ALTER TABLE tests_gnt
    ADD CONSTRAINT fk_tests_gnt_sample
        FOREIGN KEY (sample_id) REFERENCES samples(sample_id),
  ADD CONSTRAINT fk_tests_gnt_method
    FOREIGN KEY (method_id) REFERENCES methods(method_id),
  ADD CONSTRAINT fk_tests_gnt_technician
    FOREIGN KEY (technician_id) REFERENCES technicians(technician_id);

ALTER TABLE tests_gnt_results
    ADD CONSTRAINT fk_gnt_results_test
        FOREIGN KEY (test_id) REFERENCES tests_gnt(test_id),
  ADD CONSTRAINT fk_gnt_results_sieve
    FOREIGN KEY (sieve_id) REFERENCES sieves(sieve_id);

ALTER TABLE tests_gnt_summary
    ADD CONSTRAINT fk_gnt_summary_test
        FOREIGN KEY (test_id) REFERENCES tests_gnt(test_id);

ALTER TABLE todos
    ADD CONSTRAINT fk_todos_user
        FOREIGN KEY (user_id) REFERENCES users(user_id);

-- -----------------------------
-- 5) Restore FK checks
-- -----------------------------
SET FOREIGN_KEY_CHECKS = @OLD_FOREIGN_KEY_CHECKS;
