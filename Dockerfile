FROM eclipse-temurin:21-jdk-alpine
EXPOSE 8080
ADD target/k8s-app.jar k8s-app.jar
ENTRYPOINT ["java", "-jar", "/k8s-app.jar"]