# Spring Boot data starter

A minimal Gradle Spring Boot application configured with JDBC and JPA dependencies.

## Study notes

The application entry point starts the Spring context. The build includes JDBC and JPA starters and database drivers. This is a starter for further data-access exercises.

## Source and entry points

src/main/java/springboot/demo/SpringBootPracticeApplication.java.

## Getting started

Build tooling: Gradle. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./gradlew test` or `.\gradlew.bat test` on Windows. Run the application entry point in your IDE to start the application.

Build check: `./gradlew test` (Windows: `.\gradlew.bat test`).

## Local database configuration

Some examples require MySQL. Configure a local database before running the relevant examples. Replace `YOUR_DATABASE`, `YOUR_DB_USER` and `YOUR_DB_PASSWORD` in the relevant local XML configuration. Spring Boot properties accept `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` where configured. Java data-source examples use the username and password environment variables. Keep local credentials out of commits.
