package com.arpitrider.workflow;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
public class WorkflowResourceTest {

    @Test
    void runWorkflowReturnsQueued() {
        String payload = """
            {
              \"topic\": \"market analysis\",
              \"instructions\": \"Create a report about fintech trends.\"
            }
            """;

        given()
            .contentType("application/json")
            .body(payload)
        .when()
            .post("/api/workflows/run")
        .then()
            .statusCode(200)
            .body("status", is("queued"));
    }
}
