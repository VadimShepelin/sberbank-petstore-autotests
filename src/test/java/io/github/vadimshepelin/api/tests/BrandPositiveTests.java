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
import static io.qameta.allure.Allure.step;
import static org.apache.http.HttpStatus.SC_CREATED;
import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Tag("api")
@Feature("Toolshop API")
@Story("Позитивные сценарии")
@Severity(SeverityLevel.CRITICAL)
@DisplayName("Бренды: позитивные сценарии")
class BrandPositiveTests {

    private final BrandApi brandApi = new BrandApi();
    private final Brand brand = TestDataFactory.randomBrand();

    @Test
    @DisplayName("Создание бренда")
    @Description("POST /brands возвращает код 201, id нового бренда и те же данные, которые мы отправили")
    void createBrandTest() {
        Brand createdBrand = createBrand();

        step("Проверяем, что бренд получил id", () -> assertNotNull(createdBrand.id()));
        step("Проверяем название", () -> assertEquals(brand.name(), createdBrand.name()));
        step("Проверяем slug", () -> assertEquals(brand.slug(), createdBrand.slug()));
    }

    @Test
    @DisplayName("Получение бренда по id")
    @Description("GET /brands/{brandId} возвращает код 200 и бренд, который сервис вернул при создании")
    void getBrandTest() {
        Brand createdBrand = createBrand();

        Brand foundBrand = getBrand(createdBrand.id());

        step("Проверяем, что вернулся созданный бренд", () -> assertEquals(createdBrand, foundBrand));
    }

    @Test
    @DisplayName("Получение списка брендов")
    @Description("GET /brands возвращает код 200 и список, в котором есть созданный бренд")
    void getAllBrandsTest() {
        Brand createdBrand = createBrand();

        brandApi.getAll()
                .then()
                .spec(responseSpec(SC_OK))
                .body("id", hasItem(createdBrand.id()));
    }

    @Test
    @DisplayName("Поиск бренда по названию")
    @Description("GET /brands/search возвращает код 200 и только тот бренд, который мы искали")
    void searchBrandTest() {
        Brand createdBrand = createBrand();

        brandApi.search(createdBrand.name())
                .then()
                .spec(responseSpec(SC_OK))
                .body("id", contains(createdBrand.id()));
    }

    @Test
    @DisplayName("Обновление бренда целиком")
    @Description("PUT /brands/{brandId} возвращает код 200 и меняет название и slug")
    void updateBrandTest() {
        Brand createdBrand = createBrand();
        Brand newData = TestDataFactory.randomBrand();

        brandApi.update(createdBrand.id(), newData)
                .then()
                .spec(responseSpec(SC_OK))
                .body("success", equalTo(true));

        Brand foundBrand = getBrand(createdBrand.id());

        step("Проверяем новое название", () -> assertEquals(newData.name(), foundBrand.name()));
        step("Проверяем новый slug", () -> assertEquals(newData.slug(), foundBrand.slug()));
    }

    @Test
    @DisplayName("Обновление только названия бренда")
    @Description("PATCH /brands/{brandId} возвращает код 200, меняет название и не трогает slug")
    void updateBrandNameTest() {
        Brand createdBrand = createBrand();
        String newName = TestDataFactory.randomString();

        brandApi.updatePartially(createdBrand.id(), new Brand(newName, null))
                .then()
                .spec(responseSpec(SC_OK))
                .body("success", equalTo(true));

        Brand foundBrand = getBrand(createdBrand.id());

        step("Проверяем новое название", () -> assertEquals(newName, foundBrand.name()));
        step("Проверяем, что slug не изменился", () -> assertEquals(createdBrand.slug(), foundBrand.slug()));
    }

    private Brand createBrand() {
        return brandApi.create(brand)
                .then()
                .spec(responseSpec(SC_CREATED))
                .extract().as(Brand.class);
    }

    private Brand getBrand(String brandId) {
        return brandApi.get(brandId)
                .then()
                .spec(responseSpec(SC_OK))
                .extract().as(Brand.class);
    }
}
