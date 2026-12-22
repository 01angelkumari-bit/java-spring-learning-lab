# Spring Boot DevTools

A small web application for trying the development feedback loop.

## Study notes

TestController returns a response body for /add. The Maven build includes Spring Boot DevTools for local development.

## Source and entry points

src/main/java/com/test/bootdevtool/BootdevtoolApplication.java.

## Getting started

Build tooling: Maven. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./mvnw test` or `.\mvnw.cmd test` on Windows if the wrapper is present. Otherwise use `mvn test` with Maven installed. For web applications, run the application entry point in your IDE or deploy the configured web application to a compatible servlet container.

Build check: `./mvnw test` (Windows: `.\mvnw.cmd test`).
