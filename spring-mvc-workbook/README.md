# Spring MVC workbook

A collection of MVC examples for forms, uploads and exception handling.

## Concepts

This workbook groups several Spring MVC exercises around forms, view resolution, exceptions and persistence. A request enters the dispatcher, which selects a controller method and resolves its arguments. The method can populate a model and select a view.

### Form binding

`@ModelAttribute` binds request fields to a Java object. Field names in the form need to match properties on the object. The complex form example uses a user model with contact and course details. Its date field uses `@DateTimeFormat` to describe the expected format.

### Multipart requests

The upload controller accepts a `MultipartFile` alongside the form object. A browser form sending a file uses multipart encoding. The handler can read file metadata and transfer the content to a local destination. The sample's destination is a source-tree path intended for local exercises.

### Exception handling

`@ControllerAdvice` can centralize exception handling across controllers. An `@ExceptionHandler` method selects the behavior for a particular exception. The workbook also contains a handler local to `StudentController`.

### Service and DAO layers

The practice package includes a controller, service, DAO and entity. The service delegates persistence to the DAO. Java configuration assembles the data source and Hibernate infrastructure.

## Walk through the code

1. Follow `FormController` from `/complex` to `/submit-form` and compare the corresponding JSPs.
2. Read `UploadController` and `UploadUser` for multipart binding.
3. Inspect `CentralizedExceptionHandling` and the error view.
4. Follow `HomeController`, `UserService` and `UserDao` in the practice package.
5. Compare `AppConfig` with the XML resources to see the available configuration styles.

## Worked example

Trace the GET request to `/complex` and the returned `complex_home` view. The form submits to `/submit-form`, where `@ModelAttribute` binds fields into the user object. Compare the names in the JSP with the object's setters.

For `/upload`, the handler receives form data and a multipart file. It attempts a local transfer and returns either the success or form view. Compare that flow with the centralized handler for `IllegalArgumentException` and its bad-request status.

## Points to remember

- Form field names and Java property names must agree for binding.
- A logical view name is resolved to a JSP using the configured resolver.
- A local exception handler applies to its controller. Advice can apply more broadly.
- A service is a useful place for a transaction spanning multiple DAO calls.
- Redirects initiate a new request and do not automatically retain the current model.
- The workbook contains independent demonstrations. Some routes do not form one complete workflow.

## Check your understanding

**Why use `@ModelAttribute`?** It groups related form fields into a Java object.

**Why might a date fail to bind?** The submitted text may not match the expected date format.

## Practice

Add a field to the form model and its JSP, then trace binding in the controller. Write a test for the exception handler's status and view name.

## Further reading

Read the [Spring MVC reference](https://docs.spring.io/spring-framework/reference/web/webmvc.html) for form binding, views and exception handling.

## Source links

- [FormController.java](src/main/java/springmvc/complex_form_handling/controller/FormController.java)
- [UploadController.java](src/main/java/springmvc/complex_form_handling/controller/UploadController.java)
- [CentralizedExceptionHandling.java](src/main/java/springmvc/exception_handling/CentralizedExceptionHandling.java)
- [UserService.java](src/main/java/springmvc/practice/service/UserService.java)
- [AppConfig.java](src/main/java/springmvc/practice/config/AppConfig.java)

## Related study guides

- [MVC binding and templates](../docs/spring-mvc-binding.md)
- [Spring MVC request lifecycle](../docs/spring-mvc-lifecycle.md)
- [JDBC, Hibernate and JPA](../docs/persistence.md)

## Getting started

Build tooling: Maven. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./mvnw test` or `.\mvnw.cmd test` on Windows if the wrapper is present. Otherwise use `mvn test` with Maven installed. For web applications, run the application entry point in your IDE or deploy the configured web application to a compatible servlet container.

Build check: `mvn test`.

## Local database configuration

Some examples require MySQL. Configure a local database before running the relevant examples. Replace `YOUR_DATABASE`, `YOUR_DB_USER` and `YOUR_DB_PASSWORD` in the relevant local XML configuration. Spring Boot properties accept `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` where configured. Java data-source examples use the username and password environment variables. Keep local credentials out of commits.
