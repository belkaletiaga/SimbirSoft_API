# API автотесты для сервиса управления сущностями

Проект содержит набор позитивных API-тестов для всех эндпоинтов сервиса.

## Технологии
- Java 25
- Gradle
- JUnit 5
- Rest Assured
- Jackson (JSON сериализация/десериализация)
- Lombok
- Allure Report
- Параллельный запуск тестов

## Запуск сервиса (предварительное требование)
```bash
# В корне репозитория тестируемого сервиса:
make run
# или
docker compose up --build -d
```

## Запуск тестов

### Запустить все тесты
```bash
./gradlew test
```

### Сгенерировать Allure-отчёт
```bash
./gradlew test allureReport
# Открыть отчёт в браузере:
./gradlew allureServe
```

## Параллельный запуск

```bash
./gradlew testParallel
```

