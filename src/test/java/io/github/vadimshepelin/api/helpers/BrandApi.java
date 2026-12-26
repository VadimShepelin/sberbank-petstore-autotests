package io.github.vadimshepelin.api.helpers;

import io.github.vadimshepelin.api.models.Brand;
import io.restassured.response.Response;

import static io.github.vadimshepelin.api.helpers.Endpoints.BRANDS;
import static io.github.vadimshepelin.api.helpers.Endpoints.BRANDS_SEARCH;
import static io.github.vadimshepelin.api.helpers.Endpoints.BRAND_BY_ID;
import static io.github.vadimshepelin.api.helpers.Specs.requestSpec;
import static io.qameta.allure.Allure.step;
import static io.restassured.RestAssured.given;

public class BrandApi {

    public Response create(Brand brand) {
        return step("Создаём бренд", () ->
                given()
                        .spec(requestSpec())
                        .body(brand)
                        .post(BRANDS));
    }

    public Response getAll() {
        return step("Получаем список брендов", () ->
                given()
                        .spec(requestSpec())
                        .get(BRANDS));
    }

    public Response get(String brandId) {
        return step("Получаем бренд по id", () ->
                given()
                        .spec(requestSpec())
                        .get(BRAND_BY_ID, brandId));
    }

    public Response search(String name) {
        return step("Ищем бренд по названию", () ->
                given()
                        .spec(requestSpec())
                        .queryParam("q", name)
                        .get(BRANDS_SEARCH));
    }

    public Response update(String brandId, Brand brand) {
        return step("Обновляем бренд целиком", () ->
                given()
                        .spec(requestSpec())
                        .body(brand)
                        .put(BRAND_BY_ID, brandId));
    }

    public Response updatePartially(String brandId, Brand brand) {
        return step("Обновляем часть полей бренда", () ->
                given()
                        .spec(requestSpec())
                        .body(brand)
                        .patch(BRAND_BY_ID, brandId));
    }

    public Response delete(String brandId) {
        return step("Удаляем бренд", () ->
                given()
                        .spec(requestSpec())
                        .delete(BRAND_BY_ID, brandId));
    }
}
