package api.pet;

import base.BaseTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class FindbyID extends BaseTest {
    @Test
    public void testFindPetsByID() {
        int petId = 98767; // Hoặc ID của pet bạn đã tạo trước đó

        given()
                // Dùng pathParam để truyền biến vào đường dẫn URL
                .pathParam("petId", petId)
                .when()
                // Endpoint chuẩn: /pet/{petId}
                .get("/pet/{petId}")
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                // JSON trả về là 1 object, kiểm tra trực tiếp trường "id" (dạng số)
                .body("id", equalTo(petId));
    }
    @Test
    public void testFindPetsByID1() {
        int petId = 1000000000; // Hoặc ID của pet bạn đã tạo trước đó

        given()
                // Dùng pathParam để truyền biến vào đường dẫn URL
                .pathParam("petId", petId)
                .when()
                // Endpoint chuẩn: /pet/{petId}
                .get("/pet/{petId}")
                .then()
                .log().ifValidationFails()
                .statusCode(404)
                // JSON trả về là 1 object, kiểm tra trực tiếp trường "id" (dạng số)
                .body("message", equalTo("Pet not found"));
    }
    @Test
    public void testFindPetByInvalidId_ShouldReturn400() {
        // Truyền một chuỗi ký tự không thể parse thành số hợp lệ
        String invalidPetId = "invalid_id_abc";

        given()
                .pathParam("petId", invalidPetId)
                .when()
                .get("/pet/{petId}")
                .then()
                .log().ifValidationFails()
                // Kỳ vọng server trả về mã lỗi 400 Bad Request
                .statusCode(400)
                // Kiểm tra response có thông báo lỗi trả về
                .body("message", containsString("NumberFormatException"));
    }
}
