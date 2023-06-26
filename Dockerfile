# Use an official Maven image as the base image
FROM maven:3.8.3-openjdk-17-slim AS build

# Set the working directory
WORKDIR /app

# Copy the pom.xml file to the container
COPY pom.xml .

# Download the project dependencies
RUN mvn dependency:go-offline -B

# Copy the source code to the container
COPY src ./src

# Build the application JAR file
RUN mvn package -DskipTests

# Create a new stage for the final image
FROM openjdk:17-jdk-slim AS final

# Set the working directory
WORKDIR /app

# Copy the JAR file from the build stage to the final image
COPY --from=build /app/target/*.jar ./app.jar

# Expose port 8081
EXPOSE 8081

# Set the command to run the application
CMD ["java", "-jar", "app.jar"]
