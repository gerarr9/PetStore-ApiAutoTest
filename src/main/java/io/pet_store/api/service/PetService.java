package io.pet_store.api.service;

import io.pet_store.api.dto.pet.Pet;
import io.pet_store.api.specification.RequestSpec;
import io.pet_store.api.support.StatusCodes;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PetService {
    private static final String API_PET = "pet/";

    @Step("Создание питомца")
    public static void createPet(Pet pet) {
        given()
                .spec(RequestSpec.requestSpecification())
                .body(pet)
                .post(API_PET);
    }

    @Step("Удаление питомца по id Responce")
    public static Response deletePetByIdResponse(long id) {
        return given()
                .spec(RequestSpec.requestSpecification())
                .delete(API_PET + id)
                .then()
                .extract()
                .response();
    }
    @Step("Возвращение Response по id")
    public static Response getPetByIdResponse(long id) {
        return given()
                .spec(RequestSpec.requestSpecification())
                .get(API_PET + id);
    }

    @Step("Получение питомца по id")
    public static Pet getPetById(long id) {
        return getPetByIdResponse(id)
                .then().log().all()
                .statusCode(StatusCodes.CODE_200)
                .extract().as(Pet.class);
    }

    @Step("Удаление питомца по id")
    public static void deletePetById(long id) {
        given()
                .spec(RequestSpec.requestSpecification())
                .delete(API_PET + id)
                .then()
                .statusCode(StatusCodes.CODE_200);
    }
    @Step("Изменение полностью питомца")
    public static void updateFullPet(Pet pet) {
         given()
                .spec(RequestSpec.requestSpecification())
                .body(pet)
                .put(API_PET)
                .then().log().all()
                .statusCode(StatusCodes.CODE_200);
    }


}
