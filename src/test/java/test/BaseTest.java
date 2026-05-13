package test;

import controllers.EntityController;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static constants.CommonConstants.BASE_URI;

/**
 * Базовый класс для всех API-тестов.
 */
public class BaseTest {

    private static final Logger log = LoggerFactory.getLogger(BaseTest.class);

    protected EntityController entityController;

    @BeforeAll
    static void configureRestAssured() {
        RestAssured.baseURI = BASE_URI;
        RestAssured.filters(new AllureRestAssured());
        log.info("RestAssured настроен: baseURI={}", BASE_URI);
    }

    @BeforeEach
    void initController() {
        entityController = new EntityController();
    }

}
