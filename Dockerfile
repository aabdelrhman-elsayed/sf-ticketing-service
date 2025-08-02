FROM eclipse-temurin:17
RUN apt-get update && apt-get upgrade -y \
    && apt-get autoremove -y \
    && apt-get clean \
    && rm -rf /var/lib/apt/lists/*

COPY ./rds-truststore.jks /app/rds-truststore.jks
WORKDIR /app
EXPOSE 8080

ADD . /app

CMD ["java", "-Dspring.profiles.active=docker", "-jar", "/app/web/target/<<SERVICE_NAME>>.jar"]
