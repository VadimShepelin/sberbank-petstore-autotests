# Автотесты для СберБанк Онлайн и Toolshop API

UI-тест проверяет вход в СберБанк Онлайн с неверным паролем, API-тесты проверяют бренды в учебном магазине [Toolshop](https://api.practicesoftwaretesting.com/api/documentation).

Для API-тестов использован Toolshop, потому что Swagger PetStore заблокирован в России: с российских IP он отвечает кодом 403.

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
mvn clean test -Dgroups=ui
```

Только API:

```bash
mvn clean test -Dgroups=api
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
│   ├── helpers      запросы к API, адреса методов, общие настройки
│   ├── models       модель бренда
│   └── tests        позитивные и негативные API-тесты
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
