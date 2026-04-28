package test;

import io.qameta.allure.Epic;
import io.restassured.response.Response;

import jdk.jfr.Description;
import models.EntityListResponse;
import models.EntityRequest;
import models.EntityResponse;
import org.junit.jupiter.api.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import testdata.TestData;

import java.util.List;

import static testdata.TestData.DEFAULT_ENTITY;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("API тесты")
public class EntityTest extends BaseTest {

    private static final Logger log = LoggerFactory.getLogger(EntityTest.class);

    @Test
    @DisplayName("Создание сущности")
    @Description("Успешное создание новой сущности.")
    @Tags({@Tag("Positive"), @Tag("api")})
    void createEntityTest() {
        Response response = entityController.createEntity(DEFAULT_ENTITY);
        String id = response.then()
                .statusCode(200)
                .extract().asString();

        log.info("Создана сущность с id={}", id);

        assertThat(id)
                .as("ID должен быть непустой строкой")
                .isNotNull()
                .isNotBlank();
        assertThat(id)
                .isNotNull()
                .isNotEmpty()
                .matches("\\d+");
    }

    @Test
    @DisplayName("Получение сущности")
    @Description("Получить существующую сущность")
    @Tags({@Tag("Positive"), @Tag("api")})
    void getEntityTest() {
        String id = entityController.createEntity(DEFAULT_ENTITY)
                .then().statusCode(200)
                .extract().asString();

        log.info("Запрашиваем сущность id={}", id);

        EntityResponse getResponse = entityController.getEntity(id)
                .then().statusCode(200)
                .extract().as(EntityResponse.class);

        assertThat(getResponse.getId()).isEqualTo(Integer.valueOf(id));
        assertThat(getResponse.getTitle()).isEqualTo(DEFAULT_ENTITY.getTitle());
        assertThat(getResponse.getVerified()).isEqualTo(DEFAULT_ENTITY.isVerified());
        assertThat(getResponse.getImportantNumbers())
                .containsExactlyInAnyOrderElementsOf(DEFAULT_ENTITY.getImportantNumbers());
        assertThat(getResponse.getAddition().getAdditionalInfo())
                .isEqualTo(DEFAULT_ENTITY.getAddition().getAdditionalInfo());
        assertThat(getResponse.getAddition().getAdditionalNumber())
                .isEqualTo(DEFAULT_ENTITY.getAddition().getAdditionalNumber());
    }

    @Test
    @DisplayName("Получение всех сущностей")
    @Description("Запрос на получение всех сущностей")
    @Tags({@Tag("Positive"), @Tag("api")})
    void getAllEntitiesTest() {
        String id = entityController.createEntity(DEFAULT_ENTITY)
                .then().statusCode(200)
                .extract().asString();

        log.info("Проверяем присутствие id={} в getAll", id);

        EntityListResponse response = entityController.getAllEntities(null, null, null, null)
                .then().statusCode(200)
                .extract().as(EntityListResponse.class);

        List<EntityResponse> entities = response.getEntity();
        assertThat(entities).isNotNull().isNotEmpty();
        assertThat(entities).anyMatch(e -> e.getId().toString().equals(id));
    }

    @Test
    @DisplayName("Обновление сущности")
    @Description("Частично обновить существующую сущность")
    @Tags({@Tag("Positive"), @Tag("api")})
    void patchEntityTest() {
        String id = entityController.createEntity(DEFAULT_ENTITY)
                .then().statusCode(200)
                .extract().asString();

        EntityRequest updatedData = TestData.UPDATED_ENTITY;

        log.info("Обновляем сущность id={}", id);

        entityController.updateEntity(id, updatedData)
                .then().statusCode(204);

        EntityResponse actual = entityController.getEntity(id)
                .then().statusCode(200)
                .extract().as(EntityResponse.class);

        assertThat(actual.getTitle()).isEqualTo(updatedData.getTitle());
        assertThat(actual.getVerified()).isEqualTo(updatedData.isVerified());
        assertThat(actual.getImportantNumbers())
                .containsExactlyInAnyOrderElementsOf(updatedData.getImportantNumbers());
        assertThat(actual.getAddition().getAdditionalInfo())
                .isEqualTo(updatedData.getAddition().getAdditionalInfo());
        assertThat(actual.getAddition().getAdditionalNumber())
                .isEqualTo(updatedData.getAddition().getAdditionalNumber());
    }

    @Test
    @DisplayName("Удаление сущности")
    @Description("Удалить сущность и связанные дополнения")
    @Tags({@Tag("Positive"), @Tag("api")})
    void DeleteEntityTest() {
        Response createResponse = entityController.createEntity(DEFAULT_ENTITY);
        String id = createResponse.asString();

        log.info("Удаляем сущность id={}", id);

        Response deleteResponse  = entityController.deleteEntity(id);
        Assertions.assertEquals(204, deleteResponse .statusCode());
        Response deleteResponseDouble  = entityController.deleteEntity(id);
        assertThat(deleteResponseDouble.statusCode()).isIn(400, 500);
    }
}


