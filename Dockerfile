# Use a JDK 17 base image
FROM openjdk:17-jdk-slim

# Set the working directory
WORKDIR /app

# Copy the application JAR file to the container
COPY build/libs/app.jar app.

# application-secret.yml 포함
COPY src/main/resources/application-secret.yml src/main/resources/application-secret.yml

# Expose the application port
EXPOSE 8080

# Define the command to run the application
CMD ["java", "-jar", "app.jar"]