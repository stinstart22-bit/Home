package org.example;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PostmanTest {

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "https://postman-echo.com";
    }

    @Test
    public void testGetRequest() {
        given()
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
                .when()
                .get("/get")
                .then()
                .statusCode(200)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"));
    }

    @Test
    public void testPostRequest() {
        given()
                .contentType(ContentType.URLENC.withCharset("UTF-8"))
                .formParam("name1", "Leo")
                .formParam("name2", "Raf")
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("form.name1", equalTo("Leo"))
                .body("form.name2", equalTo("Raf"));
    }

    @Test
    public void testPutRequest() {
        given()
                .contentType(ContentType.URLENC.withCharset("UTF-8"))
                .formParam("pet1", "cat")
                .formParam("pet2", "dog")
                .when()
                .put("/put")
                .then()
                .statusCode(200)
                .body("form.pet1", equalTo("cat"))
                .body("form.pet2", equalTo("dog"));
    }

    @Test
    public void testPatchRequest() {
        given()
                .contentType(ContentType.URLENC.withCharset("UTF-8"))
                .formParam("name3", "Mike")
                .when()
                .patch("/patch")
                .then()
                .statusCode(200)
                .body("form.name3", equalTo("Mike"));
    }

    @Test
    public void testDeleteRequest() {
        given()
                .queryParam("name4", "Don")
                .when()
                .delete("/delete")
                .then()
                .statusCode(200)
                .body("args.name4", equalTo("Don"));
    }
}