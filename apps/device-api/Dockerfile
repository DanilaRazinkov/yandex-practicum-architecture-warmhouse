FROM eclipse-temurin:21-jdk-alpine as builder
WORKDIR app
COPY . /app
RUN ./gradlew app:build

FROM eclipse-temurin:21-jre-alpine as runner
WORKDIR app
COPY --from=builder /app/app/build/libs/app.jar /app

CMD ["java", "-jar", "/app/app.jar"]
