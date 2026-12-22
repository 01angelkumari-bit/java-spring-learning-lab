# Spring Boot JPA

A Gradle-based Spring Boot persistence example with a User entity and repository.

## Study notes

User models the persisted data and UserRepository provides the repository interface. The application configuration supplies the database connection settings.

## Source and entry points

src/main/java/springboot_jsp/practice/SpringBootJspPracticeApplication.java.

## Getting started

Build tooling: Gradle. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./gradlew test` or `.\gradlew.bat test` on Windows. Run the application entry point in your IDE to start the application.

Build check: `./gradlew test` (Windows: `.\gradlew.bat test`).

## Local database configuration

Some examples require MySQL. Configure a local database before running the relevant examples. Replace `YOUR_DATABASE`, `YOUR_DB_USER` and `YOUR_DB_PASSWORD` in the relevant local XML configuration. Spring Boot properties accept `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` where configured. Java data-source examples use the username and password environment variables. Keep local credentials out of commits.
