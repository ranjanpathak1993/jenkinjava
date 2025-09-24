FROM eclipse-temurin:17-jdk-jammy
WORKDIR /app
COPY target/jenkins-sample-1.0-SNAPSHOT.jar app.jar
ENTRYPOINT ["java","-jar","/app/app.jar"]
