FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app
COPY target/ms-replicator-agent-1.0.jar /app/ms-replicator-agent-1.0.jar
EXPOSE 8080
ENV CLIENT_URLS=
CMD ["java", "-jar", "ms-replicator-agent-1.0.jar"]