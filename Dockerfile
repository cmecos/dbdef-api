
# Use the Eclipse Temurin JDK as the base image
FROM eclipse-temurin:21-jdk AS builder

# Set the working directory
WORKDIR /workspace

# Copy the project files
COPY . .

# Ensure the Maven wrapper is executable
RUN chmod +x mvnw

# Build the project using Maven
RUN ./mvnw clean package -DskipTests

# Use a minimal JRE image for the final application
FROM eclipse-temurin:21-jre-alpine

# Set the working directory for the final image
WORKDIR /

# Copy the built JAR file from the builder stage
COPY --from=builder /workspace/target/*.jar /dbdef-api.jar

# Expose the application port
EXPOSE 8080

# Set the command to run the application
CMD ["java", "-jar", "/dbdef-api.jar"]