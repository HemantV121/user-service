FROM openjdk:21-jdk-slim

EXPOSE 9933

WORKDIR /app

COPY target/user-service.jar app.jar

CMD ["java","-jar","app.jar"]