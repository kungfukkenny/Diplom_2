import io.qameta.allure.*;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import static org.hamcrest.Matchers.*;

public class UserProfileTest extends BaseTest {
    private User testUser;
    private String token;

    @Before
    @Step("Регистрация нового пользователя перед тестом")
    public void setUp() {
        testUser = new User(
                "user_" + System.currentTimeMillis() + "@example.com",
                "password",
                "Test User"
        );
        token = createUser(testUser);
    }

    @Test
    @DisplayName("Обновление email пользователя")
    @Description("Проверка, что пользователь может обновить email при наличии токена")
    @Feature("Профиль пользователя")
    @Story("Обновление email")
    public void testUpdateUserEmailWithAuth() {
        String newEmail = "updated_" + System.currentTimeMillis() + "@example.com";
        testUser.setEmail(newEmail);

        updateUser(testUser, token)
                .then()
                .log().all()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("user.email", equalTo(newEmail));
    }

    @Test
    @DisplayName("Обновление имени пользователя")
    @Description("Проверка, что пользователь может обновить имя при наличии токена")
    @Feature("Профиль пользователя")
    @Story("Обновление имени")
    public void testUpdateUserNameWithAuth() {
        testUser.setName("New Name");

        updateUser(testUser, token)
                .then()
                .log().all()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("user.name", equalTo("New Name"));
    }

    @Test
    @DisplayName("Попытка обновления без авторизации")
    @Description("Проверка, что обновление данных без токена запрещено")
    @Feature("Профиль пользователя")
    @Story("Обновление без авторизации")
    public void testUpdateUserWithoutAuth() {
        updateUser(testUser, "")
                .then()
                .log().all()
                .statusCode(401)
                .body("message", equalTo("You should be authorised"));
    }

    @After
    @Step("Удаление пользователя после тестов")
    public void tearDown() {
        if (token != null) {
            UserClient.deleteUser(token);
        }
    }

    @Step("Создание пользователя через API")
    private String createUser(User user) {
        return UserClient.createUser(user)
                .then()
                .extract()
                .path("accessToken");
    }

    @Step("Обновление пользователя с токеном: {token}")
    private io.restassured.response.Response updateUser(User user, String token) {
        return UserClient.updateUser(user, token);
    }
}
