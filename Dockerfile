FROM openjdk:17-jdk-slim

# Set the working directory
WORKDIR /app

# Copy the application JAR file
COPY target/demo-0.0.1-SNAPSHOT.jar /app/demo.jar

# Run the application
CMD ["java", "-jar", "demo.jar"]
