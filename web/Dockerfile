# Step 1: build the Java program
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -q dependency:go-offline
COPY src ./src
RUN mvn -q -DskipTests package

# Step 2: run the built program
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/todo-list-manager-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-Xmx384m", "-jar", "app.jar"]
