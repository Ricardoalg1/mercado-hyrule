FROM node:24-alpine AS bazar
WORKDIR /web
COPY bazar/package*.json ./
RUN --mount=type=cache,target=/root/.npm npm ci --no-audit --no-fund
COPY bazar/ .
RUN NG_CLI_ANALYTICS=false npm run build -- --base-href /tienda/

FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /build
COPY pom.xml .
COPY src src
COPY --from=bazar /web/dist/bazar/browser/ src/main/resources/static/tienda/
RUN --mount=type=cache,target=/root/.m2 mvn -ntp -B package

FROM eclipse-temurin:21-jre
WORKDIR /app
RUN mkdir -p /datos && chown 10001:10001 /datos
COPY --from=build /build/target/*.jar app.jar
USER 10001
ENTRYPOINT ["java","-XX:ActiveProcessorCount=2","-Xmx256m","-jar","app.jar"]
