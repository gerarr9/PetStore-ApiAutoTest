package io.pet_store.api.service;

import io.pet_store.api.dto.user.User;
import io.pet_store.api.specification.RequestSpec;
import io.pet_store.api.support.StatusCodes;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserService {

    private static final String API_USER = "user/";


    @Step("Удаление юзера по username Responce")
    public static Response deleteUserByNameResponse(String username) {
        return given()
                .spec(RequestSpec.requestSpecification())
                .delete(API_USER + username)
                .then()
                .extract()
                .response();
    }

    @Step("Получение Response при полном обновление юзера по username ")
    public static Response getUpdateByUsernameResponse(String username, User updateUser) {
        return given()
                .spec(RequestSpec.requestSpecification())
                .body(updateUser)
                .put(API_USER + username)
                .then().log().all()
                .extract()
                .response();
    }

    @Step("Получение Response по username ")
    public static Response getResponseByUsername(String username) {
        return given()
                .spec(RequestSpec.requestSpecification())
                .get(API_USER + username);
    }

    @Step("Создание нового юзера")
    public static void createUser(User user) {
        given()
                .spec(RequestSpec.requestSpecification())
                .body(user)
                .post(API_USER)
                .then()
                .log().all()
                .statusCode(StatusCodes.CODE_200);
    }

    @Step("Получение юзера по username")
    public static User getUserByName(String username) {
        return getResponseByUsername(username)
                .then()
                .log().all()
                .extract().as(User.class);
    }

    @Step("Удаление юзера по username")
    public static void deleteUserByUsername(String username) {
        given()
                .spec(RequestSpec.requestSpecification())
                .delete(API_USER + username)
                .then()
                .log().all()
                .statusCode(StatusCodes.CODE_200);
    }

    @Step("Полное изменения юзера по username")
    public static void updateUserByUsername(String username, User updateUser) {
        given()
                .spec(RequestSpec.requestSpecification())
                .body(updateUser)
                .put(API_USER + username)
                .then()
                .log().all()
                .statusCode(StatusCodes.CODE_200);
    }
}
