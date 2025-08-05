import io.qameta.allure.Step;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class UserClient {
    private static final String BASE_URL = "https://stellarburgers.nomoreparties.site/api";

    @Step("Создание пользователя")
    public static Response createUser(User user) {
        return given()
                .header("Content-Type", "application/json")
                .body(user)
                .post(BASE_URL + "/auth/register");
    }

    @Step("Авторизация пользователя")
    public static Response login(User user) {
        return given()
                .header("Content-Type", "application/json")
                .body(user)
                .post(BASE_URL + "/auth/login");
    }

    @Step("Обновление данных пользователя")
    public static Response updateUser(User user, String token) {
        return given()
                .header("Authorization", token)
                .header("Content-Type", "application/json")
                .body(user)
                .patch(BASE_URL + "/auth/user");
    }

    @Step("Удаление пользователя")
    public static Response deleteUser(String token) {
        return given()
                .header("Authorization", token)
                .delete(BASE_URL + "/auth/user");
    }
}