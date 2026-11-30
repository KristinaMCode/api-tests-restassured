package api;

import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PostQueryTest {

    @BeforeClass
    public void setup() {
        baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void getPostByUser() {
        given()
                .queryParam("userId", 1)
                .when()
                .get("/posts")
                .then()
                .log().body()
                .statusCode(200)
                .body("size()", equalTo(10))
                .body("userId", everyItem(equalTo(1)))
                .header("Content-Type", containsString("application/json"))
                .time(lessThan(2000L));
    }

    @Test
    public void getNotUser() {
        given()
                .queryParam("userId", 999)
                .when()
                .get("/posts")
                .then()
                .log().body()
                .statusCode(200)
                .body("size()", equalTo(0));
    }
}
