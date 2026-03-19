# Use official OpenJDK image
FROM eclipse-temurin:17-jdk-alpine

# Set working directory inside container
WORKDIR /app

# Copy built JAR into image
COPY target/notificationservice-0.0.1-SNAPSHOT.jar app.jar

# Expose port your service runs on
EXPOSE 8081

# Command to run the service
ENTRYPOINT ["java","-jar","app.jar"]