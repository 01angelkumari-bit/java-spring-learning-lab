# Spring Boot JSP basics

A minimal Spring Boot web application with a JSP view.

## Study notes

MainController maps /home to a view. application.properties defines the JSP view prefix and suffix, connecting the controller response to home.jsp.

## Source and entry points

src/main/java/springboot_web/SpringBootBasicsApplication.java.

## Getting started

Build tooling: Maven. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./mvnw test` or `.\mvnw.cmd test` on Windows if the wrapper is present. Otherwise use `mvn test` with Maven installed. For web applications, run the application entry point in your IDE or deploy the configured web application to a compatible servlet container.

Build check: `./mvnw test` (Windows: `.\mvnw.cmd test`).
