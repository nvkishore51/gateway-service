FROM eclipse-temurin:17-jre

WORKDIR /app

COPY ./out/GatewayService-0.0.1-SNAPSHOT.jar gateway-service.jar

EXPOSE 5151

ENTRYPOINT ["java","-jar","gateway-service.jar"]