import io.qameta.allure.Step;
import java.util.List;
import java.util.UUID;

public class TestDataHelper {

    @Step("Генерация случайного пользователя")
    public static User generateRandomUser() {
        return new User(
                "user-" + UUID.randomUUID() + "@example.com",
                "password",
                "User-" + UUID.randomUUID().toString().substring(0, 5)
        );
    }

    @Step("Получение списка валидных ингредиентов")
    public static List<String> getValidIngredients() {
        return List.of(
                "61c0c5a71d1f82001bdaaa6d", // Флюоресцентная булка
                "61c0c5a71d1f82001bdaaa6f"  // Говяжий метеорит
        );
    }
}
