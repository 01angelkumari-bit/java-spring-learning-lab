# Spring Boot Thymeleaf

A server-rendered Spring Boot example with about and student pages.

## Study notes

AboutController and StudentController map /about and /students. Thymeleaf templates live in src/main/resources/templates.

## Source and entry points

src/main/java/com/practice/thymeleafpractical/ThymeleafPracticalApplication.java.

## Getting started

Build tooling: Maven. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./mvnw test` or `.\mvnw.cmd test` on Windows if the wrapper is present. Otherwise use `mvn test` with Maven installed. For web applications, run the application entry point in your IDE or deploy the configured web application to a compatible servlet container.

Build check: `./mvnw test` (Windows: `.\mvnw.cmd test`).
