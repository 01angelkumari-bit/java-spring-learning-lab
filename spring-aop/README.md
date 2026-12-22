# Spring AOP

A small payment service example for exploring cross-cutting concerns.

## Study notes

PaymentService and PaymentServiceImpl define the service behavior. MyAspect contains the advice example, and App starts the Spring context.

## Source and entry points

src/main/java/aop/App.java.

## Getting started

Build tooling: Maven. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./mvnw test` or `.\mvnw.cmd test` on Windows if the wrapper is present. Otherwise use `mvn test` with Maven installed. For web applications, run the application entry point in your IDE or deploy the configured web application to a compatible servlet container.

Build check: `mvn test`.
