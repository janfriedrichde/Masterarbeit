package de.friedrichjan.spring;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class RestApiTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void whenStaticJsonIsCalled_correctJsonIsReturned() {
        ResponseEntity<String> entity = restTemplate.getForEntity("http://localhost:" + port + "/api/static-json", String.class);
        assertThat(entity).isNotNull();
        assertThat(entity.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(entity.getBody()).isEqualTo("""
                {
                    "firstName": "John",
                    "surname": "Doe",
                    "birthday": "1995-05-05",
                    "placeOfBirth": "Hamburg"
                }
                """);
    }


    @Test
    void whenDatabaseProductIsFetched_correctProductIsReturned() {
        ResponseEntity<String> entity = restTemplate.getForEntity("http://localhost:" + port + "/api/database-product/1", String.class);
        assertThat(entity).isNotNull();
        assertThat(entity.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(entity.getBody()).contains("Laptop Stand");
    }


    @Test
    void whenCpuCalculationIsCalled_hashedPasswordIsReturned() {
        ResponseEntity<TestService.PasswordResponse> entity = restTemplate.getForEntity("http://localhost:" + port + "/api/cpu-calculation/gshghwghks", TestService.PasswordResponse.class);
        assertThat(entity).isNotNull();
        assertThat(entity.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(entity.getBody().hashedPassword()).endsWith("=");
        assertThat(entity.getBody().hashedPassword()).matches("^[A-Za-z0-9+/]+={0,2}$");
        assertThat(entity.getBody().millis()).isGreaterThanOrEqualTo(0);
    }

    @Test
    void whenFibonacciIsCalled_correctValueIsReturned() {
        ResponseEntity<String> entity = restTemplate.getForEntity("http://localhost:" + port + "/api/fibonacci/40", String.class);
        assertThat(entity).isNotNull();
        assertThat(entity.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(entity.getHeaders().getContentType().toString()).startsWith(MediaType.TEXT_PLAIN_VALUE);
        assertThat(entity.getBody()).isEqualTo("102334155");
    }

}
