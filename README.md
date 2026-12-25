# Автотесты для СберБанк Онлайн и PetStore

## Стек

- Java 21
- Maven
- JUnit 5
- Selenide и Cucumber для UI-теста
- Rest Assured для API-тестов
- Allure Report

## Запуск тестов

Нужны JDK 21, Maven и Google Chrome.

Все тесты:

```bash
mvn clean test
```

Только UI:

```bash
mvn clean test -Dtest=RunCucumberTest
```

Только API:

```bash
mvn clean test -Dtest=PetTest
```

## Allure Report

После запуска тестов выполните команду, отчёт откроется в браузере:

```bash
mvn allure:serve
```

## Структура проекта

```
src/test/java/io/github/vadimshepelin
├── api
│   ├── helpers      адреса методов, настройки запросов и ответов
│   ├── models       модель питомца
│   └── tests        API-тесты
├── ui
│   ├── pages        Page Object
│   ├── steps        шаги Cucumber
│   └── tests        запуск UI-теста
├── config           чтение настроек
└── factory          тестовые данные

src/test/resources
├── features              сценарий Cucumber
├── config.properties     адреса сайта и API
└── selenide.properties   настройки браузера
```
