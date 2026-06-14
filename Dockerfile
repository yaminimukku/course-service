FROM eclipse-temurin:21-jre

COPY target/course-service-1.0.0.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","/app.jar"]