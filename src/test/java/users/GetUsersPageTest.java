package users;

import base.BaseApiTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class GetUsersPageTest extends BaseApiTest {

    @Test
    public void testGetUsers_Page2() {

        Response response =
                given()
                        .spec(requestSpec)
                        .when()
                        .get("/users?page=2")
                        .then()
                        .statusCode(200)
                        .body(matchesJsonSchemaInClasspath("schemas/usersPageSchema.json"))
                        .extract().response();

        logResponse(response);

        Assert.assertEquals(response.jsonPath().getInt("page"), 2);
        Assert.assertEquals(response.jsonPath().getInt("per_page"), 6);
        Assert.assertEquals(
                response.jsonPath().getList("data").size(),
                6
        );

        Assert.assertNotNull(response.jsonPath().getString("data[0].last_name"));
        Assert.assertNotNull(response.jsonPath().getString("data[0].avatar"));
    }

    @Test
    public void testGetUsers_InvalidPage() {

        Response response =
                given()
                        .spec(requestSpec)
                        .when()
                        .get("/users?page=999999")
                        .then()
                        .statusCode(200)
                        .extract().response();

        logResponse(response);

        Assert.assertEquals(response.jsonPath().getInt("page"), 999999);
        Assert.assertEquals(response.jsonPath().getList("data").size(), 0);
    }


}