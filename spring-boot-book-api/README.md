# Spring Boot book API

A REST API example for books and authors with a file-upload endpoint.

## Concepts

This application exposes book and author resources through Spring MVC REST controllers. Services coordinate operations, Spring Data repositories access the database, and JPA entities describe the stored data.

### HTTP resources

The controller paths are `/books` and `/authors`. Collection requests retrieve or create records. Requests with an ID retrieve, update or delete a particular record. A response entity lets the controller choose a status and optional response body.

| Method | Example path | Purpose |
| --- | --- | --- |
| GET | `/books` | List books |
| GET | `/books/{id}` | Retrieve one book |
| POST | `/books` | Create a book |
| PUT | `/books/{id}` | Update a book |
| DELETE | `/books/{id}` | Delete a book |

The author controller follows the same resource pattern.

### Entity relationships

An author can have many books. The book's `@ManyToOne` association owns the `author_id` foreign key. The author's `@OneToMany` collection refers back through the `author` property. Jackson's managed and back references help represent this bidirectional relationship in JSON.

### Service and repository responsibilities

`BookService` and `AuthorService` call their repositories. A repository supplies operations such as `findAll`, `findById` and `save`. The update methods retrieve an existing record, change its fields and save it.

### Multipart uploads

`FileController` accepts multipart requests at `/upload/image` and `/upload/file`. `FileUploadHelper` handles the local file operation. `WebConfig` maps the configured upload directory for resource access.

## Walk through the code

1. Read `Book.java` and `Author.java` and identify the owning association.
2. Follow `BookController` into `BookService` and `BookRepository`.
3. Compare the response paths for a found and missing ID.
4. Inspect `FileController` and the upload directory setting.
5. Configure a local MySQL database before exercising the endpoints.

## Worked example

Follow a GET request for `/books/{id}` through `BookController`, `BookService` and `BookRepository`. A found book is returned in a response entity. The controller has a not-found path for a missing book.

With a disposable database, create an author and a book associated with that author. Retrieve the book and inspect the JSON relationship. Then update the title and retrieve it again. Compare the result with a request for an unknown ID.

## Points to remember

- A REST controller writes response bodies through message converters.
- HTTP status codes communicate the outcome of a request.
- An entity relationship must be maintained consistently on both Java sides.
- Repository interfaces are implemented by Spring Data at runtime.
- An absent record needs an explicit response decision.
- The application uses local file storage for the upload demonstration.

## Check your understanding

**Why does the book own the association?** Its mapping declares the foreign-key column.

**What is the purpose of a service layer?** It groups application operations and keeps controllers focused on HTTP handling.

## Practice

Create an author, then create a book linked to that author in a disposable database. Retrieve the book by ID and inspect the response. Add tests for an unknown ID and an update to an existing book.

## Further reading

Read the [Spring MVC REST controller guide](https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller/ann-restcontroller.html), [Spring Data JPA reference](https://docs.spring.io/spring-data/jpa/reference/) and [Hibernate association guide](https://docs.hibernate.org/stable/orm/userguide/html_single/).

## Source links

- [BookController.java](src/main/java/com/sb_api_test/controller/BookController.java)
- [AuthorController.java](src/main/java/com/sb_api_test/controller/AuthorController.java)
- [BookService.java](src/main/java/com/sb_api_test/service/BookService.java)
- [BookRepository.java](src/main/java/com/sb_api_test/repository/BookRepository.java)
- [FileController.java](src/main/java/com/sb_api_test/controller/FileController.java)

## Related study guides

- [Entity associations](../docs/hibernate-associations.md)
- [Spring Data JPA queries](../docs/spring-data-queries.md)
- [REST APIs](../docs/rest-apis.md)
- [JDBC, Hibernate and JPA](../docs/persistence.md)
- [Spring MVC request lifecycle](../docs/spring-mvc-lifecycle.md)
- [Testing](../docs/testing.md)

## Getting started

Build tooling: Maven. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./mvnw test` or `.\mvnw.cmd test` on Windows if the wrapper is present. Otherwise use `mvn test` with Maven installed. For web applications, run the application entry point in your IDE or deploy the configured web application to a compatible servlet container.

Build check: `./mvnw test` (Windows: `.\mvnw.cmd test`).

## Local database configuration

Some examples require MySQL. Configure a local database before running the relevant examples. Replace `YOUR_DATABASE`, `YOUR_DB_USER` and `YOUR_DB_PASSWORD` in the relevant local XML configuration. Spring Boot properties accept `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` where configured. Java data-source examples use the username and password environment variables. Keep local credentials out of commits.
