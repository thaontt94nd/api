package api.pet;
import base.BaseTest;
import org.junit.jupiter.api.Test;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static io.restassured.RestAssured.given;

public class AddPet extends BaseTest {
    @Test
    public void testCreateAndGetPet() {
        String requestBody = """
            {
              "id": 98768,
              "category": { "id": 1, "name": "Dogs1" },
              "name": "Milu",
              "photoUrls": ["https://example.com/milu.jpg"],
              "tags": [{ "id": 101, "name": "friendly" }],
              "status": "available"
            }
            """;

        // 1. Tạo mới Pet (Tự nhận baseURI và Content-Type từ BaseTest)
        given()
                .body(requestBody)
                .when()
                .post("/pet")
                .then()
                .statusCode(200)
                .body("category.name", equalTo("Dogs1"))
                .body("name", equalTo("Milu"));

        // 2. Lấy thông tin Pet vừa tạo
        given()
                .when()
                .get("/pet/98768")
                .then()
                .statusCode(200)
                .body("name", equalTo("Milu"));
    }
    @Test
    public void AddPet_405() {
        // Gửi một body sai định dạng cấu trúc / không phải JSON hợp lệ
        String invalidPayload = "{ \"id\": \"not_a_valid_number\", \"name\": 12345 }";

        given()
                .body(invalidPayload)
                .when()
                .post("/pet")
                .then()
                .log().ifValidationFails()
                // Kỳ vọng mã lỗi theo tài liệu Swagger Petstore
                .statusCode(405);
    }
}
