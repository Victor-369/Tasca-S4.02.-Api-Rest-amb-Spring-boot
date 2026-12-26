# Stage 1: build the application with a full JDK
FROM eclipse-temurin:25-jdk AS build
WORKDIR /app
# Dependencies go first so Docker can cache them while only the code changes
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
RUN ./mvnw -B dependency:go-offline
COPY src/ src/
# Tests are run before building the image, not here
RUN ./mvnw -B package -DskipTests

# Stage 2: run the application with only a JRE
FROM eclipse-temurin:25-jre
WORKDIR /app
RUN useradd --system appuser
COPY --from=build /app/target/*.jar app.jar
# Avoid running the application as root
USER appuser
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
