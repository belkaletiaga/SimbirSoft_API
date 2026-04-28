package controllers;

import io.qameta.allure.Step;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import models.EntityRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static constants.CommonConstants.BASE_URI;
import static io.restassured.RestAssured.filters;
import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;

/**
 * Клиент для взаимодействия с Entity API.
 * Каждый метод соответствует одной точке доступа из спецификации Swagger.
 */
public class EntityController {
    private static final Logger log = LoggerFactory.getLogger(EntityController.class);

    private final RequestSpecification baseSpec;

    private static final String CREATE_PATH   = "/api/create";
    private static final String DELETE_PATH   = "/api/delete/{id}";
    private static final String GET_PATH      = "/api/get/{id}";
    private static final String GET_ALL_PATH  = "/api/getAll";
    private static final String PATCH_PATH    = "/api/patch/{id}";

    public EntityController() {
        baseSpec  = given()
                .baseUri(BASE_URI)
                .filters(new RequestLoggingFilter(), new ResponseLoggingFilter());
    }

    @Step("Отправить POST запрос на `/api/create`.")
    public Response createEntity(EntityRequest request) {
        log.debug("Создание сущности: {}", request);
        return given(baseSpec)
                .contentType(JSON)
                .body(request)
                .when()
                .post(CREATE_PATH)
                .andReturn();
    }

    @Step("Отправить GET запрос на `/api/get/{id}` с валидным ID.")
    public Response getEntity(String id) {
        log.debug("Получение сущности id={}", id);
        return given(baseSpec)
                .accept(JSON)
                .pathParam("id", id)
                .when()
                .get(GET_PATH)
                .andReturn();
    }

    @Step("Отправить GET запрос на `/api/getAll`")
    public Response getAllEntities(String title, Boolean verified, Integer page, Integer perPage) {
        log.debug("Получение всех сущностей: title={}, verified={}, page={}, perPage={}",
                title, verified, page, perPage);

        RequestSpecification spec = given(baseSpec)
                .accept("application/json");
        if (title != null)    spec = spec.queryParam("title", title);
        if (verified != null) spec = spec.queryParam("verified", verified);
        if (page != null)     spec = spec.queryParam("page", page);
        if (perPage != null)  spec = spec.queryParam("perPage", perPage);
        return spec.get(GET_ALL_PATH)
                .andReturn();
    }

    @Step("Отправить PATCH запрос на `/api/patch/{id}` с телом, содержащим новые значения.")
    public Response updateEntity(String id, EntityRequest request) {
        log.debug("Обновление сущности id={}: {}", id, request);
        return given(baseSpec)
                .contentType(JSON)
                .pathParam("id", id)
                .body(request)
                .when()
                    .patch(PATCH_PATH)
                    .andReturn();
    }

    @Step("Отправить DELETE запрос на `/api/delete/{id}`.")
    public Response deleteEntity(String id) {
        log.debug("Удаление сущности id={}", id);
        return given(baseSpec)
                .accept(JSON)
                .pathParam("id", id)
                .when()
                .delete(DELETE_PATH)
                .andReturn();
    }
}
