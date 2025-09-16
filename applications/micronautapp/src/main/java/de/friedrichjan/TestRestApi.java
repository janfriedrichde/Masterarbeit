package de.friedrichjan;

import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.PathVariable;

@Controller("/api")
public class TestRestApi {

    private final TestService testService;

    public TestRestApi(TestService testService) {
        this.testService = testService;
    }

    @Get("static-json")
    public String staticJson() {
        return """
                {
                    "firstName": "John",
                    "surname": "Doe",
                    "birthday": "1995-05-05",
                    "placeOfBirth": "Hamburg"
                }
                """;
    }

    @Get("database-product/{id}")
    public ProductDto getDatabaseProduct(@PathVariable long id) {
        return testService.fetchProduct(id);
    }

    @Get("cpu-calculation/{password}")
    public TestService.PasswordResponse cpuCalculation(@PathVariable String password) {
        return testService.hashPassword(password);
    }

    @Get(value = "fibonacci/{number}", produces = MediaType.TEXT_PLAIN)
    public long fibonacci(@PathVariable int number) {
        return testService.fib(number);
    }

}
