package io.github.vadimshepelin.api.tests;

import io.github.vadimshepelin.api.helpers.BrandApi;
import io.github.vadimshepelin.api.models.Brand;
import io.github.vadimshepelin.factory.TestDataFactory;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static io.github.vadimshepelin.api.helpers.Specs.responseSpec;
import static org.apache.http.HttpStatus.SC_CONFLICT;
import static org.apache.http.HttpStatus.SC_CREATED;
import static org.apache.http.HttpStatus.SC_NOT_FOUND;
import static org.apache.http.HttpStatus.SC_OK;
import static org.apache.http.HttpStatus.SC_UNAUTHORIZED;
import static org.apache.http.HttpStatus.SC_UNPROCESSABLE_ENTITY;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;

@Tag("api")
@Feature("Toolshop API")
@Story("Негативные сценарии")
@Severity(SeverityLevel.NORMAL)
@DisplayName("Бренды: негативные сценарии")
class BrandNegativeTests {

    private static final String UNKNOWN_ID = "unknown";
    private static final String NOT_FOUND_MESSAGE = "Requested item not found";

    private final BrandApi brandApi = new BrandApi();
    private final Brand brand = TestDataFactory.randomBrand();

    @Test
    @DisplayName("Создание бренда без названия")
    @Description("POST /brands без поля name возвращает код 422 и сообщение, что название обязательно")
    void createBrandWithoutNameTest() {
        brandApi.create(new Brand(null, brand.slug()))
                .then()
                .spec(responseSpec(SC_UNPROCESSABLE_ENTITY))
                .body("name", hasItem("The name field is required."));
    }

    @Test
    @DisplayName("Создание бренда с занятым slug")
    @Description("POST /brands с уже существующим slug возвращает код 409 и сообщение об ошибке")
    void createDuplicateBrandTest() {
        createBrand();

        brandApi.create(brand)
                .then()
                .spec(responseSpec(SC_CONFLICT))
                .body("slug", hasItem("A brand already exists with this slug."));
    }

    @Test
    @DisplayName("Получение несуществующего бренда")
    @Description("GET /brands/{brandId} с неизвестным id возвращает код 404 и сообщение об ошибке")
    void getUnknownBrandTest() {
        brandApi.get(UNKNOWN_ID)
                .then()
                .spec(responseSpec(SC_NOT_FOUND))
                .body("message", equalTo(NOT_FOUND_MESSAGE));
    }

    @Test
    @DisplayName("Обновление несуществующего бренда")
    @Description("PUT /brands/{brandId} с неизвестным id возвращает код 404 и сообщение об ошибке")
    void updateUnknownBrandTest() {
        brandApi.update(UNKNOWN_ID, brand)
                .then()
                .spec(responseSpec(SC_NOT_FOUND))
                .body("message", equalTo(NOT_FOUND_MESSAGE));
    }

    @Test
    @DisplayName("Удаление бренда без авторизации")
    @Description("DELETE /brands/{brandId} без токена возвращает код 401, бренд остаётся на месте")
    void deleteBrandWithoutAuthTest() {
        String brandId = createBrand().id();

        brandApi.delete(brandId)
                .then()
                .spec(responseSpec(SC_UNAUTHORIZED))
                .body("message", equalTo("Unauthorized"));

        brandApi.get(brandId)
                .then()
                .spec(responseSpec(SC_OK));
    }

    private Brand createBrand() {
        return brandApi.create(brand)
                .then()
                .spec(responseSpec(SC_CREATED))
                .extract().as(Brand.class);
    }
}
