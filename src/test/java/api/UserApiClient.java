package api;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class UserApiClient {

    private static final String BASE_URL = "https://stellarburgers.education-services.ru";

    static {
        RestAssured.baseURI = BASE_URL;
    }

    @Step("Создание пользователя через API с email: {0}")
    public static String createUser(String email, String password, String name) {
        Response response = given()
                .contentType("application/json")
                .body(Map.of(
                        "email", email,
                        "password", password,
                        "name", name
                ))
                .post("/api/auth/register");

        if (response.statusCode() != 200) {
            throw new IllegalStateException("Не удалось создать пользователя через API, статус: "
                    + response.statusCode() + ", тело: " + response.asString());
        }
        return response.jsonPath().getString("accessToken");
    }

    @Step("Логин пользователя через API и получение accessToken")
    public static String loginUser(String email, String password) {
        Response response = given()
                .contentType("application/json")
                .body(Map.of(
                        "email", email,
                        "password", password
                ))
                .post("/api/auth/login");

        return response.jsonPath().getString("accessToken");
    }

    @Step("Удаление пользователя через API")
    public static void deleteUser(String accessToken) {
        if (accessToken != null) {
            given()
                    .header("Authorization", accessToken)
                    .delete("/api/auth/user");
        }
    }
}