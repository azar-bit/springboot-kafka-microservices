# Dockerfile
FROM eclipse-temurin:17-jdk
WORKDIR /app

# Copy the jar file built by Maven or Gradle
COPY target/*.jar producerApplication.jar

# Expose the application port (optional, set per service)
EXPOSE 9094

ENTRYPOINT ["java", "-jar", "producerApplication.jar"]
