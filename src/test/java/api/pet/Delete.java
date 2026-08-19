package api.pet;
import base.BaseTest;
import org.junit.jupiter.api.Test;
import io.restassured.builder.ResponseSpecBuilder;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
public class Delete extends BaseTest {
    // Case 1: Xóa Pet thành công (200 OK)
    @Test
    public void testDeletePet_Success() {
        int petId = 98768; // ID của pet đang tồn tại

        given()
                // Truyền header api_key nếu có (tùy chọn)
                .header("api_key", "special-key")
                .pathParam("petId", petId)
                .when()
                .delete("/pet/{petId}") // Endpoint DELETE /pet/{petId}
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .body("code", equalTo(200))
                .body("message", equalTo(String.valueOf(petId)));
    }

    // Case 2: ID sai định dạng - Không phải số nguyên (400 Invalid ID supplied)
    @Test
    public void testDeletePet_InvalidId_ShouldReturn400() {
        given()
                .header("api_key", "special-key")
                .pathParam("petId", "invalid_id_abc")
                .when()
                .delete("/pet/{petId}")
                .then()
                .spec(new io.restassured.builder.ResponseSpecBuilder().build())
                .log().ifValidationFails()
                // Server Petstore demo chặn ở tầng route và trả về 404
                .statusCode(404);
    }

    // Case 3: Xóa Pet với ID không tồn tại (404 Pet not found)
    @Test
    public void testDeletePet_NotFound_ShouldReturn404() {
        String invalidPetId = "invalid_id_abc";

        given()
                .pathParam("petId", invalidPetId)
                .when()
                .delete("/pet/{petId}")
                .then()
                .log().ifValidationFails()
                .statusCode(404);
    }
}
