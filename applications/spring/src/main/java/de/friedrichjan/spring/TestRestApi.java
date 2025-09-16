package de.friedrichjan.spring;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TestRestApi {

    private final TestService testService;

    public TestRestApi(TestService testService) {
        this.testService = testService;
    }

    @GetMapping("static-json")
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

    @GetMapping("database-product/{id}")
    public ProductDto getDatabaseProduct(@PathVariable long id) {
        return testService.fetchProduct(id);
    }

    @GetMapping("cpu-calculation/{password}")
    public TestService.PasswordResponse cpuCalculation(@PathVariable String password) {
        return testService.hashPassword(password);
    }

    @GetMapping(value = "fibonacci/{number}", produces = MediaType.TEXT_PLAIN_VALUE)
    public String fibonacci(@PathVariable int number) {
        return String.valueOf(testService.fib(number)); // Spring throws a conversion error when a long is returned for TEXT_PLAIN_VALUE
    }

}
