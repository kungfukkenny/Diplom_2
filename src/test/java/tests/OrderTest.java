import io.qameta.allure.*;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import static org.hamcrest.Matchers.*;

public class OrderTest extends BaseTest {

    @Test
    @Description("Создание заказа с авторизованным пользователем")
    @Feature("Создание заказа")
    @Story("Успешное создание заказа при наличии токена")
    @DisplayName("Создание заказа с авторизацией")
    public void testCreateOrderWithAuth() {
        User user = generateUser();
        String accessToken = registerUser(user);
        createOrderWithToken(accessToken);
    }

    @Step("Генерация случайного пользователя")
    private User generateUser() {
        return TestDataHelper.generateRandomUser();
    }

    @Step("Регистрация пользователя и получение accessToken")
    private String registerUser(User user) {
        return UserClient.createUser(user)
                .then()
                .extract()
                .path("accessToken");
    }

    @Step("Создание заказа с полученным токеном")
    private void createOrderWithToken(String token) {
        Order order = new Order(TestDataHelper.getValidIngredients());
        OrderClient.createOrder(order, token)
                .then()
                .statusCode(200)
                .body("success", equalTo(true));
    }
}
