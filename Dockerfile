# syntax=docker/dockerfile:1
FROM eclipse-temurin:17-jdk
WORKDIR /app

COPY . .

RUN chmod +x ./gradlew
RUN chmod +x ./start.sh

EXPOSE 8080
CMD ["sh", "./start.sh"]
