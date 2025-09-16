package de.friedrichjan;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.hamcrest.CoreMatchers;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.endsWith;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.*;

@QuarkusTest
class RestApiTest {

    @Test
    void whenStaticJsonIsCalled_correctJsonIsReturned() {
        given()
                .when().get("/api/static-json")
                .then()
                .statusCode(200)
                .body(is("""
                {
                    "firstName": "John",
                    "surname": "Doe",
                    "birthday": "1995-05-05",
                    "placeOfBirth": "Hamburg"
                }
                """));
    }

    @Test
    void whenDatabaseProductIsFetched_correctProductIsReturned() {
        given()
                .when().get("/api/database-product/1")
                .then()
                .statusCode(200)
                .body(CoreMatchers.containsString("Laptop Stand"));
    }

    @Test
    void whenCpuCalculationIsCalled_hashedPasswordIsReturned() {
        given()
                .when().get("/api/cpu-calculation/gshghwghks")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("hashedPassword", endsWith("="))
                .body("hashedPassword", matchesPattern("^[A-Za-z0-9+/]+={0,2}$"))
                .body("millis", greaterThanOrEqualTo(0));
    }

    @Test
    void whenFibonacciIsCalled_correctValueIsReturned() {
        given()
                .when().get("/api/fibonacci/40")
                .then()
                .statusCode(200)
                .contentType(ContentType.TEXT)
                .body(is("102334155"));
    }


}