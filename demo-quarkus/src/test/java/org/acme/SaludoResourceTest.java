package org.acme;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class SaludoResourceTest {
    @Test
    void testHelloEndpoint() {
        given()
                .when().get("/api/saludo")
                .then()
                .statusCode(200)
                .body("mensaje", is("Hola comunidad y "
                        + "asistentes JCONFGT2025 desde Quarkus!"));
    }

}