package de.friedrichjan;

import io.quarkus.test.common.QuarkusTestResource;
import io.quarkus.test.junit.QuarkusIntegrationTest;

@QuarkusIntegrationTest
@QuarkusTestResource(MariaDbTestcontainerResource.class)
class RestApiIT extends RestApiTest {
    // Execute the same tests but in packaged mode.
}
