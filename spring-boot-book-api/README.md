# Spring Boot book API

A REST API example for books and authors with a file-upload endpoint.

## Study notes

BookController and AuthorController expose CRUD routes under /books and /authors. Services and repositories separate request handling from persistence. FileController handles image uploads at /upload/image.

## Source and entry points

src/main/java/com/sb_api_test/SbBookTestApplication.java.

## Getting started

Build tooling: Maven. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./mvnw test` or `.\mvnw.cmd test` on Windows if the wrapper is present. Otherwise use `mvn test` with Maven installed. For web applications, run the application entry point in your IDE or deploy the configured web application to a compatible servlet container.

Build check: `./mvnw test` (Windows: `.\mvnw.cmd test`).

## Local database configuration

Some examples require MySQL. Configure a local database before running the relevant examples. Replace `YOUR_DATABASE`, `YOUR_DB_USER` and `YOUR_DB_PASSWORD` in the relevant local XML configuration. Spring Boot properties accept `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` where configured. Java data-source examples use the username and password environment variables. Keep local credentials out of commits.
