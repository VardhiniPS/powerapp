# Use Java 17 runtime image
FROM eclipse-temurin:17-jdk

# Application working directory
WORKDIR /app

# Copy generated jar file
COPY target/powerreading-0.0.1-SNAPSHOT.jar app.jar

# Application port
EXPOSE 8080

# Start Spring Boot application
ENTRYPOINT ["java","-jar","app.jar"]