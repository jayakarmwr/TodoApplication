# Step 1: Use a lightweight Java image
FROM eclipse-temurin:17-jdk-alpine

# Step 2: Set the working directory inside the container
WORKDIR /app

# Step 3: Copy the built jar file into the container
# The jar name will be created after mvn clean package
COPY target/*.jar app.jar

# Step 4: Expose the port your Spring Boot app runs on (default: 8080)
EXPOSE 8082

# Step 5: Run the jar file
ENTRYPOINT ["java", "-jar", "app.jar"]
