# Use official OpenJDK image
FROM eclipse-temurin:17-jdk-alpine

# Set working directory inside container
WORKDIR /app

# Copy the built JAR into iamge
COPY target/emailservice-0.0.1-SNAPSHOT.jar app.jar

# Expose port your service runs on
EXPOSE 8083

# Command to run the service
ENTRYPOINT ["java","-jar","app.jar"]