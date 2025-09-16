package de.friedrichjan;

import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.MediaType;
import io.micronaut.http.client.HttpClient;
import io.micronaut.runtime.server.EmbeddedServer;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@MicronautTest
class RestApiTest {

    @Inject
    EmbeddedServer server;

    HttpClient client;

    @BeforeEach
    void setup() {
        client = HttpClient.create(server.getURL());
    }

    @AfterEach
    void cleanup() {
        Optional.ofNullable(client).ifPresent(HttpClient::close);
    }

    @Test
    void whenStaticJsonIsCalled_correctJsonIsReturned() {
        var response = callApi("/api/static-json", String.class);

        assertEquals(HttpStatus.OK, response.getStatus());
        assertEquals("""
                {
                    "firstName": "John",
                    "surname": "Doe",
                    "birthday": "1995-05-05",
                    "placeOfBirth": "Hamburg"
                }
                """,  response.getBody().orElseThrow());
    }

    @Test
    void whenDatabaseProductIsFetched_correctProductIsReturned() {
        var response = callApi("/api/database-product/1", String.class);

        assertEquals(HttpStatus.OK, response.getStatus());
        assertTrue(response.getBody().orElseThrow().contains("Laptop Stand"));
    }

    @Test
    void whenCpuCalculationIsCalled_hashedPasswordIsReturned() {
        var response = callApi("/api/cpu-calculation/gshghwghks", TestService.PasswordResponse.class);

        assertEquals(HttpStatus.OK, response.getStatus());
        assertEquals(MediaType.APPLICATION_JSON_TYPE, response.getContentType().orElseThrow());
        assertTrue(response.getBody().orElseThrow().hashedPassword().endsWith("="));
        assertTrue(response.getBody().orElseThrow().hashedPassword().matches("^[A-Za-z0-9+/]+={0,2}$"));
        assertTrue(response.getBody().orElseThrow().millis() >= 0);
    }

    @Test
    void whenFibonacciIsCalled_correctValueIsReturned() {
        var response = callApi("/api/fibonacci/40", String.class);

        assertEquals(HttpStatus.OK, response.getStatus());
        assertEquals(MediaType.TEXT_PLAIN_TYPE, response.getContentType().orElseThrow());
        assertEquals("102334155", response.getBody().orElseThrow());
    }

    private <T>HttpResponse<T> callApi(String endpoint, Class<T> clazz) {
        HttpRequest<?> request = HttpRequest.GET(endpoint);
        return client.toBlocking().exchange(request, clazz);
    }

}