package com.mediplus.tests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

public class DeleteEndpointTest extends BaseTest {

    @Test
    public void deletePost_ShouldReturn200() {
        given()
        .when()
            .delete("/posts/1")
        .then()
            .statusCode(200);
    }
}
