import org.junit.After;
import org.junit.Before;
import io.restassured.RestAssured;
import io.qameta.allure.Step;

public class BaseTest {
    protected String token;
    protected User testUser;

    @Before
    public void setUp() {
        configureBaseUri();
        testUser = generateTestUser();
    }

    @After
    public void tearDown() {
        deleteTestUserIfAuthorized();
    }

    @Step("Установка базового URI для API")
    protected void configureBaseUri() {
        RestAssured.baseURI = "https://stellarburgers.nomoreparties.site/api";
    }

    @Step("Генерация тестового пользователя")
    protected User generateTestUser() {
        return new User(
                "test-" + System.currentTimeMillis() + "@example.com",
                "password",
                "TestUser"
        );
    }

    @Step("Удаление тестового пользователя, если авторизован")
    protected void deleteTestUserIfAuthorized() {
        if (token != null) {
            UserClient.deleteUser(token);
        }
    }
}
