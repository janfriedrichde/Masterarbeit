package de.friedrichjan;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/api")
public class TestRestApi {

    private final TestService testService;

    public TestRestApi(TestService testService) {
        this.testService = testService;
    }

    @GET
    @Path("static-json")
    @Produces(MediaType.APPLICATION_JSON)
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

    @GET
    @Path("database-product/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public ProductDto getDatabaseProduct(@PathParam("id") long id) {
        return testService.fetchProduct(id);
    }

    @GET
    @Path("cpu-calculation/{password}")
    @Produces(MediaType.APPLICATION_JSON)
    public TestService.PasswordResponse cpuCalculation(@PathParam("password") String password) {
        return testService.hashPassword(password);
    }

    @GET
    @Path("fibonacci/{number}")
    @Produces(MediaType.TEXT_PLAIN)
    public long fibonacci(@PathParam("number") int number) {
        return testService.fib(number);
    }

}
