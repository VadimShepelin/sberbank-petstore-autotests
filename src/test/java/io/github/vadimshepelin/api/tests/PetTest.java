package io.github.vadimshepelin.api.tests;

import io.github.vadimshepelin.api.models.Pet;
import io.github.vadimshepelin.factory.TestDataFactory;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.github.vadimshepelin.api.helpers.Endpoints.PET;
import static io.github.vadimshepelin.api.helpers.Endpoints.PET_BY_ID;
import static io.github.vadimshepelin.api.helpers.Specs.requestSpec;
import static io.github.vadimshepelin.api.helpers.Specs.responseSpec;
import static io.qameta.allure.Allure.step;
import static io.restassured.RestAssured.given;
import static org.apache.http.HttpStatus.SC_NOT_FOUND;
import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Feature("API PetStore")
@DisplayName("API PetStore")
class PetTest {

    private static final String NOT_FOUND_MESSAGE = "Pet not found";

    private final Pet pet = TestDataFactory.randomPet();

    @AfterEach
    void deletePet() {
        step("Удаляем питомца после теста", () -> {
            given()
                    .spec(requestSpec())
                    .delete(PET_BY_ID, pet.id());
        });
    }

    @Test
    @Story("Создание питомца")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Создание питомца")
    @Description("POST /pet возвращает код 200 и те же данные, которые мы отправили")
    void createPet() {
        Pet createdPet = sendCreateRequest();

        step("Проверяем, что в ответе данные созданного питомца", () -> assertEquals(pet, createdPet));
    }

    @Test
    @Story("Получение питомца")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Получение питомца по id")
    @Description("GET /pet/{petId} возвращает код 200 и данные питомца, которого мы создали")
    void getPet() {
        sendCreateRequest();

        Pet foundPet = step("Получаем питомца по id", () ->
                given()
                        .spec(requestSpec())
                        .when()
                        .get(PET_BY_ID, pet.id())
                        .then()
                        .spec(responseSpec(SC_OK))
                        .extract().as(Pet.class));

        step("Проверяем, что вернулся именно этот питомец", () -> assertEquals(pet, foundPet));
    }

    @Test
    @Story("Получение питомца")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Получение несуществующего питомца")
    @Description("GET /pet/{petId} для неизвестного id возвращает код 404 и сообщение об ошибке")
    void getUnknownPet() {
        step("Запрашиваем питомца, которого нет, и проверяем ошибку", () -> {
            given()
                    .spec(requestSpec())
                    .when()
                    .get(PET_BY_ID, pet.id())
                    .then()
                    .spec(responseSpec(SC_NOT_FOUND))
                    .body("message", equalTo(NOT_FOUND_MESSAGE));
        });
    }

    private Pet sendCreateRequest() {
        return step("Создаём питомца", () ->
                given()
                        .spec(requestSpec())
                        .body(pet)
                        .when()
                        .post(PET)
                        .then()
                        .spec(responseSpec(SC_OK))
                        .extract().as(Pet.class));
    }
}
