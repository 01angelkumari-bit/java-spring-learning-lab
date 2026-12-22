# Java & Spring Learning Lab

A collection of hands-on Java, Spring Framework and Spring Boot exercises. Each folder contains its original example code and notes on the concepts demonstrated.

## Study path

1. Start with [Java foundations](docs/java-foundations.md) and the object-oriented examples.
2. Explore [concurrent I/O](docs/java-concurrency.md) through the socket chat.
3. Study [dependency injection](docs/spring-dependency-injection.md) and [AOP](docs/spring-aop-transactions.md).
4. Compare [JDBC](docs/spring-jdbc.md) with [Hibernate and JPA](docs/persistence.md).
5. Trace the [MVC lifecycle](docs/spring-mvc-lifecycle.md) and [Boot startup](docs/spring-boot-lifecycle.md).
6. Follow the [REST API guide](docs/rest-apis.md), then practice [testing](docs/testing.md).

## Reference library

| Topic | Study guide |
| --- | --- |
| Java foundations | [Read the guide](docs/java-foundations.md) |
| Spring dependency injection | [Read the guide](docs/spring-dependency-injection.md) |
| Spring MVC request lifecycle | [Read the guide](docs/spring-mvc-lifecycle.md) |
| JDBC, Hibernate and JPA | [Read the guide](docs/persistence.md) |
| Spring Boot lifecycle | [Read the guide](docs/spring-boot-lifecycle.md) |
| REST APIs | [Read the guide](docs/rest-apis.md) |
| AOP and transactions | [Read the guide](docs/spring-aop-transactions.md) |
| Testing | [Read the guide](docs/testing.md) |
| Spring JDBC mapping | [Read the guide](docs/spring-jdbc.md) |
| Java concurrent I/O | [Read the guide](docs/java-concurrency.md) |
| Spring Data JPA queries | [Read the guide](docs/spring-data-queries.md) |
| Spring bean configuration | [Read the guide](docs/spring-bean-configuration.md) |
| Entity associations | [Read the guide](docs/hibernate-associations.md) |
| MVC binding and templates | [Read the guide](docs/spring-mvc-binding.md) |

Each project README includes a code walkthrough, key points, review questions, practice exercises and links to the relevant source files. The reference guides connect concepts across projects.

## Projects

| Project | Focus |
| --- | --- |
| [Java OOP basics](java-oop-basics/README.md) | Small examples of object creation, constructors and inheritance. |
| [Java socket chat](java-socket-chat/README.md) | A console chat between one client and one server using Java sockets. |
| [Spring Core dependency injection](spring-core-di/README.md) | A collection of Spring container examples using XML and annotations. |
| [Spring AOP](spring-aop/README.md) | A small payment service example for exploring cross-cutting concerns. |
| [Spring JDBC](spring-jdbc/README.md) | Student data-access examples using JdbcTemplate and DAO classes. |
| [Hibernate entity mapping](hibernate-entity-mapping/README.md) | A Hibernate example using Student and certificate entities with MySQL. |
| [Spring ORM](spring-orm/README.md) | A student DAO example integrating Spring and Hibernate. |
| [Spring MVC search](spring-mvc-search/README.md) | A JSP-based MVC example with a search form and redirect. |
| [Spring MVC workbook](spring-mvc-workbook/README.md) | A collection of MVC examples for forms, uploads and exception handling. |
| [Spring Boot JSP basics](spring-boot-jsp/README.md) | A minimal Spring Boot web application with a JSP view. |
| [Spring Boot DevTools](spring-boot-devtools/README.md) | A small web application for trying the development feedback loop. |
| [Spring Boot JPA](spring-boot-jpa/README.md) | A Gradle-based Spring Boot persistence example with a User entity and repository. |
| [Spring Boot data starter](spring-boot-data-starter/README.md) | A minimal Gradle Spring Boot application configured with JDBC and JPA dependencies. |
| [Spring Boot Thymeleaf](spring-boot-thymeleaf/README.md) | A server-rendered Spring Boot example with about and student pages. |
| [Spring Boot book API](spring-boot-book-api/README.md) | A REST API example for books and authors with a file-upload endpoint. |

## Working with the examples

Open each project folder separately in IntelliJ IDEA. Maven and Gradle projects include their own build files. Database examples require a local database and configuration as described in the project README. Older Spring MVC examples may require a compatible servlet container.

The examples are independent learning exercises. See each project for its entry point and available build commands.

## Verification

With Java 17, the Maven projects passed test compilation, both Gradle projects passed Java compilation, and the standalone Java examples compiled. The Thymeleaf application also passed its existing test suite. Database-backed examples require local MySQL configuration to run.

The portfolio uses placeholder database settings. Generated build output, IDE metadata and local uploads are excluded.
