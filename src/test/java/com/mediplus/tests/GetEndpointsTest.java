package com.mediplus.tests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GetEndpointsTest extends BaseTest {

    @Test
    public void getPostById_ShouldReturn200_AndCorrectId() {
        given()
        .when()
            .get("/posts/1")
        .then()
            .statusCode(200)
            .body("id", equalTo(1));
    }
}
