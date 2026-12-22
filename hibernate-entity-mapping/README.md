# Hibernate entity mapping

A Hibernate example using Student and certificate entities with MySQL.

## Study notes

The entity classes describe the persistence model. hibernate_utility creates the Hibernate infrastructure, and config.xml contains the connection and mapping settings.

## Source and entry points

src/main/java/hibernate_entity/App.java.

## Getting started

Build tooling: Maven. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./mvnw test` or `.\mvnw.cmd test` on Windows if the wrapper is present. Otherwise use `mvn test` with Maven installed. For web applications, run the application entry point in your IDE or deploy the configured web application to a compatible servlet container.

Build check: `mvn test`.

## Local database configuration

Some examples require MySQL. Configure a local database before running the relevant examples. Replace `YOUR_DATABASE`, `YOUR_DB_USER` and `YOUR_DB_PASSWORD` in the relevant local XML configuration. Spring Boot properties accept `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` where configured. Java data-source examples use the username and password environment variables. Keep local credentials out of commits.
