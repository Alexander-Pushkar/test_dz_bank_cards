# --- Этап сборки (Build Stage) ---
# 1. Используем образ Maven с OpenJDK 17 для сборки приложения
FROM maven:3.8.5-openjdk-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
# 5. Собираем приложение, пропуская тесты для ускорения сборки Docker-образа
RUN mvn clean package -DskipTests

# --- Этап выполнения (Runtime Stage) ---
# 6. Используем минимальный образ OpenJDK 17 для запуска приложения
FROM openjdk:17-jdk-slim
WORKDIR /app
# 8. Копируем собранный JAR-файл из этапа сборки
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
# 10. Определяем команду для запуска приложения при старте контейнера
ENTRYPOINT ["java", "-jar", "app.jar"]
