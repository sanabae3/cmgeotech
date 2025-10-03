package com.dev.cmgeotech;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.containers.MySQLContainer;

@SpringBootTest
@Testcontainers
@ActiveProfiles("test") // picks application-test.properties if you have it
class CmgeotechApplicationIT {

    // Use a recent MySQL image; align with production major if you can
    @Container
    static final MySQLContainer<?> MYSQL =
            new MySQLContainer<>("mysql:8.4")
                    .withDatabaseName("ged_gnt")
                    .withUsername("test")
                    .withPassword("test");

    @DynamicPropertySource
    static void registerProps(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", MYSQL::getJdbcUrl);
        registry.add("spring.datasource.username", MYSQL::getUsername);
        registry.add("spring.datasource.password", MYSQL::getPassword);
        registry.add("spring.datasource.driver-class-name",
                () -> "com.mysql.cj.jdbc.Driver");

        // Hibernate schema mgmt stays off; Flyway will own DDL
        registry.add("spring.jpa.hibernate.ddl-auto", () -> "none");

        // Let Flyway run on this container
        registry.add("spring.flyway.enabled", () -> "true");
        registry.add("spring.flyway.baseline-on-migrate", () -> "true");
        registry.add("spring.flyway.validate-on-migrate", () -> "true");
    }

    @Test
    void contextStarts_andFlywayMigrationsRun() {
        // If the context boots, container + Flyway worked.
        // Add simple repository smoke checks here later if you’d like.
    }
}
