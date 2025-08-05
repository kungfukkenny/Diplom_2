import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class OrderClient {
    private static final String BASE_URL = "https://stellarburgers.nomoreparties.site/api";

    @Step("Создание заказа")
    public static Response createOrder(Order order, String token) {
        return given()
                .header("Authorization", token)
                .header("Content-Type", "application/json")
                .body(order)
                .post(BASE_URL + "/orders");
    }

    @Step("Получение заказов пользователя")
    public static Response getUserOrders(String token) {
        return given()
                .header("Authorization", token)
                .get(BASE_URL + "/orders");
    }
}