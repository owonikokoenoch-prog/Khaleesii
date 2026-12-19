# 1. Base image with Java 17 and Maven
FROM maven:3.8.5-openjdk-17

# 2. Create a folder for the app
WORKDIR /app

# 3. Copy your code into the folder
COPY . .

# 4. Build the app
RUN mvn clean package -DskipTests

# 5. Port
EXPOSE 8080

# 6. Start the app
CMD ["sh", "-c", "java -Dserver.port=${PORT:-8080} -jar target/*.jar"]
