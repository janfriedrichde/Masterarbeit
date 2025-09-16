package de.friedrichjan;

import io.quarkus.test.common.DevServicesContext;
import io.quarkus.test.common.QuarkusTestResourceLifecycleManager;

import org.slf4j.Logger;
import org.testcontainers.containers.JdbcDatabaseContainer;
import org.testcontainers.containers.MariaDBContainer;
import org.testcontainers.containers.output.Slf4jLogConsumer;
import org.testcontainers.shaded.com.google.common.collect.ImmutableMap;

import java.util.Map;

public class MariaDbTestcontainerResource implements QuarkusTestResourceLifecycleManager, DevServicesContext.ContextAware {

    private static final Logger log = org.slf4j.LoggerFactory.getLogger(MariaDbTestcontainerResource.class);
    private JdbcDatabaseContainer<?> container;

    @Override
    public void setIntegrationTestContext(DevServicesContext context) {
    }

    @Override
    public Map<String, String> start() {
        container = new MariaDBContainer<>("mariadb:11.7.2-noble")
                .withLogConsumer(new Slf4jLogConsumer(log))
                .withInitScripts("init.sql");

        container.start();

        // return a map containing the configuration the application needs to use the service
        return ImmutableMap.of(
                "quarkus.datasource.username", container.getUsername(),
                "quarkus.datasource.password", container.getPassword(),
                "quarkus.datasource.jdbc.url", container.getJdbcUrl());
    }

    @Override
    public void stop() {
        container.stop();
    }
}