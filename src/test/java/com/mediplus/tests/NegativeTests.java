package com.mediplus.tests;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
import java.util.Map;

public class NegativeTests extends BaseTest {

    @Test
    public void getUser_NonExisting_ShouldReturn404() {
        given()
            .accept(ContentType.JSON)
        .when()
            .get("/users/9999")
        .then()
            .statusCode(404);
    }

    @Test
    public void registerWithoutPassword_ShouldReturn400() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("email", "sydney@fife");
        given()
            .contentType(ContentType.JSON)
            .body(payload)
        .when()
            .post("/register")
        .then()
            .statusCode(400)
            .body("error", not(isEmptyOrNullString()));
    }
}
