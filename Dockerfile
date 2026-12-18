# ---------- Stage 1: build the JAR with Gradle ----------
FROM eclipse-temurin:25-jdk AS build
WORKDIR /workspace

# Copy Gradle files first so dependencies are cached between builds
COPY gradlew settings.gradle build.gradle ./
COPY gradle gradle
RUN chmod +x gradlew && ./gradlew --no-daemon dependencies > /dev/null

COPY src src
RUN ./gradlew --no-daemon bootJar -x test

# ---------- Stage 2: small runtime image ----------
FROM eclipse-temurin:25-jre
WORKDIR /app

RUN useradd --system --uid 1001 spring
USER spring

COPY --from=build /workspace/build/libs/*.jar app.jar

EXPOSE 9090
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
