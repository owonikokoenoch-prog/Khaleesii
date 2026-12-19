#1.Download a box that has java and Maven installed
FROM maven:3.8.6-openjdk-18-slim AS build

#2.Create a folder for our app
WORKDIR/app

#3.Copy your code into the folder
COPY..

#4.Build the app(This might take a few minutes in the logs)
RUN mvn clean package-DskipTests

#5.Tell Render to use port 8080
EXPOSE 8080

#6.Start the app
CMD["java","-jar","target/*.jar"]