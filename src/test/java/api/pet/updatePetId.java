package api.pet;

import base.BaseTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.core.IsEqual.equalTo;

public class updatePetId extends BaseTest {
    @Test
    public void testUpdatePetWithFormData_Success() {
        int petId = 98768; // ID của pet cần cập nhật (đã tạo trước đó)

        given()
                // 1. Chỉ định Content-Type dạng x-www-form-urlencoded
                .contentType(ContentType.URLENC)
                // 2. Truyền path parameter vào URL
                .pathParam("petId", petId)
                // 3. Truyền dữ liệu formData
                .formParam("name", "Milu Updated Form")
                .formParam("status", "sold")
                .when()
                // Endpoint chuẩn: POST /pet/{petId}
                .post("/pet/{petId}")
                .then()
                .log().ifValidationFails()
                // Phản hồi thành công trả về 200 kèm body kết quả
                .statusCode(200)
                .body("code", equalTo(200))
                .body("message", equalTo(String.valueOf(petId)));
    }
    @Test
    public void testUpdatePetWithFormData_405() {
        int petId = 98768; // ID của pet cần cập nhật (đã tạo trước đó)

        given()
                // Gửi sai định dạng Content-Type (gửi text/plain thay vì form-data/x-www-form-urlencoded)
                // hoặc gửi payload form không hợp lệ để trigger lỗi 405 Invalid input
                .contentType(ContentType.TEXT)
                .pathParam("petId", petId)
                .body("invalid_unsupported_data_format")
                .when()
                .post("/pet/{petId}")
                .then()
                .log().ifValidationFails()
                // Kỳ vọng mã lỗi 405 theo tài liệu Swagger Petstore
                .statusCode(405);
    }

}
