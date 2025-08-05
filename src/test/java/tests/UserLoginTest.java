import io.qameta.allure.*;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.hamcrest.Matchers.*;

public class UserLoginTest {
    private User user;
    private String token;

    @Before
    @Step("Создание пользователя перед тестом")
    public void setUp() {
        user = new User("test-login-" + System.currentTimeMillis() + "@example.com", "password", "loginUser");
        token = createUser(user);
    }

    @Test
    @DisplayName("Успешная авторизация существующего пользователя")
    @Description("Тест проверяет, что пользователь может войти в систему с корректными данными")
    @Feature("Авторизация")
    @Story("Позитивная авторизация")
    public void testLoginWithValidCredentials() {
        loginUser(user)
                .then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("accessToken", notNullValue());
    }

    @Test
    @DisplayName("Авторизация с неверным паролем")
    @Description("Тест проверяет, что пользователь не может войти с неправильным паролем")
    @Feature("Авторизация")
    @Story("Негативная авторизация")
    public void testLoginWithInvalidPassword() {
        User invalidUser = new User(user.getEmail(), "wrong-password", user.getName());
        loginUser(invalidUser)
                .then()
                .statusCode(401)
                .body("message", equalTo("email or password are incorrect"));
    }

    @After
    @Step("Удаление пользователя после теста")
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

    @Step("Логин пользователя: {user.email}")
    private io.restassured.response.Response loginUser(User user) {
        return UserClient.login(user);
    }
}
