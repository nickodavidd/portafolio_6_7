package com.mediplus.tests;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class AuthSecurityTest {

    private static final String BEARER_URL = "https://httpbin.org/bearer";

    @Test
    public void bearerWithValidToken_ShouldReturn200() {
        given()
            .baseUri(BEARER_URL)
            .accept(ContentType.JSON)
            .header("Authorization", "Bearer VALID_TOKEN")
        .when()
            .get()
        .then()
            .statusCode(200)
            .body("authenticated", equalTo(true));
    }

    @Test
    public void bearerWithoutToken_ShouldReturn401() {
        given()
            .baseUri(BEARER_URL)
            .accept(ContentType.JSON)
        .when()
            .get()
        .then()
            .statusCode(401);
    }

    @Test
    public void bearerWithMalformedToken_ShouldReturn401() {
        given()
            .baseUri(BEARER_URL)
            .accept(ContentType.JSON)
            .header("Authorization", "Bearer")
        .when()
            .get()
        .then()
            .statusCode(401);
    }

    @Test
    public void bearerWithWrongScheme_ShouldReturn401() {
        given()
            .baseUri(BEARER_URL)
            .accept(ContentType.JSON)
            .header("Authorization", "Token 123")
        .when()
            .get()
        .then()
            .statusCode(401);
    }
}
