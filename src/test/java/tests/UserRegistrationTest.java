import io.qameta.allure.*;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import static org.hamcrest.Matchers.*;

public class UserRegistrationTest extends BaseTest {

    @Test
    @DisplayName("Успешная регистрация пользователя")
    @Description("Проверка, что пользователь может успешно зарегистрироваться с валидными данными")
    @Feature("Регистрация")
    @Story("Создание нового пользователя")
    public void testSuccessfulUserRegistration() {
        User user = generateRandomUser();

        registerUser(user)
                .then()
                .log().all()
                .statusCode(200)
                .body("success", equalTo(true));
    }

    @Step("Генерация случайного пользователя")
    private User generateRandomUser() {
        return TestDataHelper.generateRandomUser();
    }

    @Step("Регистрация пользователя: {user.email}")
    private io.restassured.response.Response registerUser(User user) {
        return UserClient.createUser(user);
    }
}

