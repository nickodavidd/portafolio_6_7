package com.mediplus.tests;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PostEndpointsTest extends BaseTest {

    @Test
    public void createPost_ShouldReturn201_AndId() {
        String requestBody = "{\"title\": \"foo\", \"body\": \"bar\", \"userId\": 1}";

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/posts")
        .then()
            .statusCode(201)
            .body("id", notNullValue());
    }
}
