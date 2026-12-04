# shilin-leonov

Учебный REST-сервис интернет-магазина на Java 25, Spring Boot 4.1.1, Maven и PostgreSQL. Основан на предоставленном примере проекта и учебном шаблоне GitVerse.

## Запуск

1. Установите JDK 25 и PostgreSQL.
2. Создайте базу `shop_db` (`CREATE DATABASE shop_db;`).
3. Укажите параметры подключения в `src/main/resources/application.yaml` или переменных окружения `DB_URL`, `DB_USER`, `DB_PASSWORD`. По умолчанию пользователь и пароль — `postgres`.
4. Выполните `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`). При установленном Maven можно использовать `mvn spring-boot:run`.

API доступен на http://localhost:8080. Для сборки: `./mvnw clean package`. Тест контекста требует доступной базы данных.

## API

- GET, POST `/api/categories`
- GET, POST `/api/products`
- GET, DELETE `/api/products/{id}`
- POST `/api/customers`
- GET `/api/customers/{customerId}/cart`
- POST `/api/customers/{customerId}/cart/items`
- DELETE `/api/customers/{customerId}/cart/items/{productId}`
- POST `/api/orders`
- GET `/api/orders/{id}`
- PATCH `/api/orders/{id}/status`
- GET `/api/orders/statistics`

## Архитектура

`controller` — REST API; `service` — бизнес-логика; `repository` — Spring Data JPA; `model` — сущности и DTO; `exception` — обработка ошибок.

Шаблон: https://gitverse.ru/rdblkv/guu-practice-template
