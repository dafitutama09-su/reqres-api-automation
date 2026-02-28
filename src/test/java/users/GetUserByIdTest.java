package users;

import base.BaseApiTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class GetUserByIdTest extends BaseApiTest {

    @Test
    public void testGetUser_ValidUser() {

        Response response =
                given()
                        .spec(requestSpec)
                        .when()
                        .get("/users/2")
                        .then()
                        .statusCode(200)
                        .body(matchesJsonSchemaInClasspath("schemas/singleUserSchema.json"))
                        .extract().response();

        logResponse(response);

        Assert.assertEquals(response.jsonPath().getInt("data.id"), 2);
        Assert.assertTrue(
                response.jsonPath().getString("data.email")
                        .contains("reqres.in")
        );
    }

    @Test
    public void testGetUser_NotFound() {

        Response response =
                given()
                        .spec(requestSpec)
                        .when()
                        .get("/users/23")
                        .then()
                        .statusCode(404)
                        .body(matchesJsonSchemaInClasspath("schemas/emptySchema.json"))
                        .extract().response();

        logResponse(response);
    }
}