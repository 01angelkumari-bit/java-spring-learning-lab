# REST APIs with Spring MVC

## Resources and HTTP methods

An API exposes resources through URLs. The book application uses collections at `/books` and `/authors`, with individual records identified by an ID. HTTP methods express the requested operation.

| Method | Typical purpose | Common response |
| --- | --- | --- |
| GET | Read a resource | 200 when found |
| POST | Create a resource | 201 when created |
| PUT | Replace or update a resource | 200 or 204 on success |
| DELETE | Remove a resource | 204 or 200 on success |

The table describes common API conventions. Inspect the controllers for the exact statuses returned by this example.

## Request and response bodies

`@RequestBody` asks Spring to convert the request body into a Java object. A `ResponseEntity` carries a status, headers and an optional body. JSON conversion uses configured message converters.

```java
@GetMapping("/{id}")
public ResponseEntity<Book> getBook(@PathVariable int id) {
    Book book = bookService.getBook(id);
    return book == null
        ? ResponseEntity.notFound().build()
        : ResponseEntity.ok(book);
}
```

This abbreviated example illustrates the found and missing paths. Consult the actual controller for its exception handling.

## Layer responsibilities

The controller handles HTTP inputs and outputs. A service coordinates the operation. A repository accesses persistent entities. This separation makes each part easier to reason about and test.

## Relationships and JSON

The book refers to an author. Serializing both sides of a bidirectional relationship can recurse. The project uses Jackson managed and back references to describe the JSON direction.

## Points to remember

- A path variable identifies part of the URL.
- A missing record needs a deliberate HTTP response.
- A multipart request carries a file as a separate form part.
- A database operation can fail after the controller has accepted a request.
- Test both successful and missing-record responses.

## Practice and review

With a disposable database, create an author and then a book linked to that author. Retrieve it by ID and update its title. Describe what each layer does during the request. Add a controller test for an ID that does not exist.

Continue with the [book API project](../spring-boot-book-api/README.md) and [Spring REST controller guide](https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller/ann-restcontroller.html).
