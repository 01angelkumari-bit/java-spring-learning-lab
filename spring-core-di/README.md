# Spring Core dependency injection

A collection of Spring container examples using XML and annotations.

## Study notes

The packages cover constructor, reference, primitive and collection injection, XML autowiring by name and type, stereotype annotations and bean lifecycle callbacks. Compare the matching files in src/main/resources with the Java entry points.

## Source and entry points

src/main/java contains a Main class in each example package.

## Getting started

Build tooling: Maven. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./mvnw test` or `.\mvnw.cmd test` on Windows if the wrapper is present. Otherwise use `mvn test` with Maven installed. For web applications, run the application entry point in your IDE or deploy the configured web application to a compatible servlet container.

Build check: `mvn test`.
