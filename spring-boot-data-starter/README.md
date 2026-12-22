# Spring Boot data starter

A minimal Gradle Spring Boot application configured with JDBC and JPA dependencies.

## Concepts

This is a minimal Spring Boot starting point for data-access practice. Its Gradle build includes JDBC and JPA starters and database drivers. The application currently contains the Boot entry point and a context test.

### Starters and auto-configuration

A starter groups dependencies for a common use case. Boot evaluates the available classes, configuration and existing beans when deciding which components to configure. A database connection still needs suitable settings.

### JDBC and JPA

JDBC provides a connection and statement API. Spring's `JdbcTemplate` simplifies common JDBC operations. JPA defines an object-relational mapping API that a provider implements. Spring Data JPA can create repository implementations for entities.

Both approaches can exist in one application. Choose the approach for each operation based on the need for explicit SQL or entity lifecycle management.

### Gradle build

The build declares plugins, a Java toolchain and dependencies. Runtime-only drivers are available when the application runs. Test dependencies support the test source set.

## Walk through the code

1. Read `build.gradle` and identify the JDBC and JPA starters.
2. Inspect `SpringBootPracticeApplication` and its `SpringApplication.run` call.
3. Open the test class and identify what the context test checks.
4. Configure a local database before starting the application if auto-configuration requires a connection.

## Worked example

Open `build.gradle` and find the JDBC and JPA starters. The runtime dependencies include database drivers. The application has no repository or controller yet, so a successful compile only establishes that the source builds.

As a next exercise, configure a local database and add one entity and repository. Observe which beans are created at startup. Write a test that saves a record and reads it back by ID.

## Points to remember

- A starter supplies dependencies. It does not create domain classes or repositories.
- A driver must match the selected database.
- Boot's context can fail to start when data-source configuration is incomplete.
- The Gradle wrapper runs the build with the project-selected Gradle distribution.
- This starter has no business endpoints or implemented data operations yet.

## Check your understanding

**What does the JPA starter add?** Dependencies for Spring Data JPA and the supporting persistence stack.

**Does adding a JDBC driver create a database?** No. The database and connection settings must be provided for a database-backed run.

## Practice

Add a small entity and repository in a local copy. Configure a disposable database, save one record and retrieve it by ID. Then add a test that verifies the expected result.

## Further reading

Read the [Spring Boot reference](https://docs.spring.io/spring-boot/reference/) and [Spring Data JPA reference](https://docs.spring.io/spring-data/jpa/reference/).

## Source links

- [SpringBootPracticeApplication.java](src/main/java/springboot/demo/SpringBootPracticeApplication.java)
- [build.gradle](build.gradle)
- [application.properties](src/main/resources/application.properties)

## Related study guides

- [Spring Boot lifecycle](../docs/spring-boot-lifecycle.md)
- [JDBC, Hibernate and JPA](../docs/persistence.md)

## Getting started

Build tooling: Gradle. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./gradlew test` or `.\gradlew.bat test` on Windows. Run the application entry point in your IDE to start the application.

Build check: `./gradlew test` (Windows: `.\gradlew.bat test`).

## Local database configuration

Some examples require MySQL. Configure a local database before running the relevant examples. Replace `YOUR_DATABASE`, `YOUR_DB_USER` and `YOUR_DB_PASSWORD` in the relevant local XML configuration. Spring Boot properties accept `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` where configured. Java data-source examples use the username and password environment variables. Keep local credentials out of commits.
