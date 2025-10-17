# Bank Cards REST API

![Java](https://img.shields.io/badge/Java-17-blue.svg)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-green.svg)
![Spring Security](https://img.shields.io/badge/Spring%20Security-6.x-brightgreen.svg)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-13-blue.svg)
![Docker](https://img.shields.io/badge/Docker-20.10%2B-blue.svg)
![Maven](https://img.shields.io/badge/Build-Maven-orange.svg)

## Описание Проекта

Это RESTful API для управления банковскими картами, разработанное на Spring Boot. Приложение предоставляет функциональность для регистрации пользователей, аутентификации (с использованием JWT), а также для выполнения операций с банковскими картами, таких как создание, просмотр, пополнение и блокировка.

Проект использует:
*   **Spring Boot 3.x** для быстрой разработки REST API.
*   **Spring Security 6.x** для аутентификации и авторизации на основе JWT.
*   **PostgreSQL** в качестве базы данных.
*   **Docker Compose** для легкого развертывания приложения и базы данных.

## Функциональность

*   **Аутентификация и Авторизация:**
    *   Регистрация новых пользователей (`/api/auth/register`).
    *   Вход в систему и получение JWT токена (`/api/auth/login`).
    *   Защищенные эндпоинты с использованием JWT.
    *   Ролевая модель: `USER`, `ADMIN`.
*   **Управление Картами:**
    *   Создание новой банковской карты.
    *   Просмотр списка всех карт пользователя.
    *   Просмотр деталей конкретной карты.
    *   Пополнение баланса карты.
    *   Блокировка/разблокировка карты.
*   **Валидация данных** на стороне сервера.
*   **Обработка ошибок** с информативными сообщениями.

## Технологии

*   **Backend:** Java 17, Spring Boot 3.x, Spring Security 6.x, Lombok
*   **База данных:** PostgreSQL 13
*   **Сборка:** Maven
*   **Контейнеризация:** Docker, Docker Compose
*   **Безопасность:** JWT (JSON Web Tokens)
*   **Документация API:** SpringDoc OpenAPI (Swagger UI)

## Начало Работы

Эти инструкции помогут вам развернуть и запустить проект на вашей локальной машине.

### Предварительные требования

Для запуска проекта вам потребуется:
*   **Java Development Kit (JDK) 17** или выше.
*   **Maven 3.6+**.
*   **Docker Desktop** (включает Docker Engine и Docker Compose) или отдельно **Docker Engine** и **Docker Compose** (версии 20.10+ и 1.28+ соответственно).

### Запуск с Docker Compose (Рекомендуемый способ)

Это самый простой способ запустить приложение вместе с базой данных.

1.  **Клонируйте репозиторий:**
    ```bash
    git clone <URL_ВАШЕГО_РЕПОЗИТОРИЯ>
    cd bank_rest-main # Или как называется ваша корневая папка
    ```

2.  **Соберите проект Maven:**
    Перейдите в корневую директорию проекта (где находится `pom.xml`) и выполните:
    ```bash
    mvn clean install -DskipTests
    ```
    Эта команда скомпилирует Java-код и создаст JAR-файл, который будет использоваться для сборки Docker-образа. `-DskipTests` пропускает выполнение тестов на этапе сборки.

3.  **Запустите Docker Compose:**
    В той же корневой директории, где находится `docker-compose.yml`, выполните:
    ```bash
    docker compose up -d
    ```
    *   `-d` запускает контейнеры в фоновом режиме.

4.  **Проверьте статус контейнеров:**
    Убедитесь, что все контейнеры запущены:
    ```bash
    docker compose ps
    ```

5.  **Просмотрите логи приложения (опционально, но рекомендуется):**
    Чтобы убедиться, что ваше Spring Boot приложение полностью инициализировалось и готово:
    ```bash
    docker compose logs -f bank_rest-main-app
    ```
    Дождитесь сообщения о старте приложения (например, `Started BankcardsApplication in X seconds`).

### Доступ к API

После успешного запуска Docker Compose, ваше приложение будет доступно по адресу: `http://localhost:8080`.

*   **Документация API (Swagger UI):**
    *   `http://localhost:8080/swagger-ui.html`
    *   `http://localhost:8080/swagger-ui/index.html`

### Остановка приложения

Чтобы остановить и удалить контейнеры, сети и тома (кроме тома с данными БД, если он не был явно удален):
```bash
docker compose down

