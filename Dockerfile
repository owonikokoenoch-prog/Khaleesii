#step1:Download java and Maven to build our app
From Maven:3.8.5-openjdk-17 AS build
WORKDIR/app
Copy...
RUN mvn clean package-DskipTests

#2:Create a lightweight box to run the app
FROM openjdk:17-jdk-slim
WORKDIR/app
#copy the finished app from step 1 into this lightweightbox
COPY --from=build/app/target/*.jarapp.jar

#Tell the cloud sever to listen on port 8080
Expose8080

#The command to actually start the app
ENTRYPOINT["java","jar","app.jar"]