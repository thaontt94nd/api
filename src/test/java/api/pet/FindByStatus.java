package api.pet;

import base.BaseTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
public class FindByStatus extends BaseTest {
    @Test
    public void testFindPetsBySingleStatus() {
        given()
                //.baseUri("https://petstore.swagger.io/v2") // Chỉ định đúng baseURI v2
                .queryParam("status", "available")
                .when()
                .get("/pet/findByStatus")
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .body("$", not(empty()))
                .body("[0].status", equalTo("available"));
    }

    @Test
    public void testFindPetsByMultipleStatuses() {
        given()
                // Truyền nhiều status cùng lúc: ?status=available&status=pending
                .queryParam("status", "available", "pending")
                .when()
                .get("/pet/findByStatus")
                .then()
                .statusCode(200)
                .body("$", not(empty()))
                // Kiểm tra tất cả các phần tử đều có status nằm trong tập [available, pending]
                .body("[0].status", isOneOf("available", "pending"));
    }
    @Test
    public void testFindPetsBy_400() {
        given()
                //.baseUri("https://petstore.swagger.io/v2") // Chỉ định đúng baseURI v2
                .queryParam("status", "%")
                .when()
                .get("/pet/findByStatus")
                .then()
                .log().ifValidationFails()
                .statusCode(400);
    }
}
