package api.pet;

import base.BaseTest;
import org.junit.jupiter.api.Test;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UpdatePet extends BaseTest {
    @Test
    public void testUPDATEGetPet() {
        String requestBody = """
            {
              "id": 98766,
              "category": { "id": 1, "name": "Dogs1" },
              "name": "Milu1",
              "photoUrls": ["https://example.com/milu.jpg"],
              "tags": [{ "id": 101, "name": "friendly" }],
              "status": "available"
            }
            """;

        // 1. update Pet (Tự nhận baseURI và Content-Type từ BaseTest)
        given()
                .body(requestBody)
                .when()
                .put("/pet")
                .then()
                .statusCode(200)
                .body("category.name", equalTo("Dogs1"))
                .body("name", equalTo("Milu1"));

        // 2. Lấy thông tin Pet vừa tạo
        given()
                .when()
                .get("/pet/98766")
                .then()
                .statusCode(200)
                .body("name", equalTo("Milu1"));
    }
    @Test
    public void update_400() {
        // Gửi một body sai định dạng cấu trúc / không phải JSON hợp lệ
        String invalidPayload = "{\"id\": a,\n" +
                "              \"category\": { \"id\": 1, \"name\": \"Dogs1\" },\n" +
                "              \"name\": \"Milu1\",\n" +
                "              \"photoUrls\": [\"https://example.com/milu.jpg\"],\n" +
                "              \"tags\": [{ \"id\": 101, \"name\": \"friendly\" }],\n" +
                "              \"status\": \"available\"}";

        given()
                .body(invalidPayload)
                .when()
                .put("/pet")
                .then()
                .log().ifValidationFails()
                // Kỳ vọng mã lỗi theo tài liệu Swagger Petstore
                .statusCode(400);
    }
    @Test
    public void update_404() {
        // Gửi một body sai định dạng cấu trúc / không phải JSON hợp lệ
        String nonExistingPetPayload = """
            {
              "id": 999999999,
              "category": { "id": 1, "name": "Dogs" },
              "name": "GhostPet",
              "photoUrls": ["https://example.com/ghost.jpg"],
              "tags": [{ "id": 1, "name": "invisible" }],
              "status": "available"
            }
            """;

        given()
                .body(nonExistingPetPayload)
                .when()
                .put("/pet")
                .then()
                .log().ifValidationFails()
                // Kỳ vọng mã lỗi theo tài liệu Swagger Petstore
                .statusCode(404);
    }
    @Test
    public void update_405() {
        // Gửi một body sai định dạng cấu trúc / không phải JSON hợp lệ
        String invalidPayload = """
            {
              "id": "invalid_string_id",
              "name": 12345,
              "status": "unknown_status"
            }
            """;

        given()
                .body(invalidPayload)
                .when()
                .put("/pet")
                .then()
                .log().ifValidationFails()
                // Kỳ vọng mã lỗi theo tài liệu Swagger Petstore
                .statusCode(405);
    }
}
