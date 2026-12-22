# Spring Boot Thymeleaf

A server-rendered Spring Boot example with about and student pages.

## Concepts

Thymeleaf renders server-side HTML templates. A Spring MVC controller supplies model attributes and returns a logical template name. Boot configures template integration when the relevant starter is present.

### Model attributes

The student controller creates a list of `Student` objects and adds it to the model under the key `students`. The template can iterate over the collection and read properties through JavaBean accessors.

```java
model.addAttribute("students", students);
return "students";
```

The returned name selects the `students.html` template in the configured templates directory.

### Template expressions

Thymeleaf attributes such as `th:each` repeat an element for each collection item. `th:text` renders a value as text. Expressions such as `${student.name}` access a property of the current item.

```html
<tr th:each="student : ${students}">
    <td th:text="${student.name}">Name</td>
</tr>
```

This small example illustrates iteration over the model collection.

### Request flow

The browser requests `/students`. Spring selects the controller method. The controller populates the model and returns the view name. Thymeleaf renders HTML, which the browser displays. The about route follows the same general flow.

## Walk through the code

1. Inspect `Student.java` for the properties exposed to the template.
2. Follow `StudentController.showStudents` as it creates the list.
3. Compare the model key with expressions in `templates/students.html`.
4. Read `AboutController` and `about.html` for the second view.
5. Run the existing test suite, then start the application and visit both routes.

## Worked example

Request `/students`. The controller creates a list and stores it under the model key `students`. The template uses `th:each` to create a row per item and `th:text` to render the ID, name, age, course and marks.

Change the model key in a local copy and update the template expression to match. Then try an empty list and add a message for the empty case.

## Points to remember

- A model attribute name must match the template expression.
- The controller returns a logical view name.
- A template can include ordinary HTML as fallback content.
- The example uses an in-memory list. It does not read students from a database.
- An empty collection should produce a useful page state.

## Check your understanding

**What happens if the model key changes?** The template must use the new key to access the same data.

**Where does rendering happen?** On the server before the HTML response reaches the browser.

## Practice

Add a course filter to the controller and display the selected course in the template. Test a course with no matching students and add an empty-state message.

## Further reading

Read the [Thymeleaf tutorial](https://www.thymeleaf.org/doc/tutorials/3.1/usingthymeleaf.html) for expressions and iteration, and the [Spring Boot servlet reference](https://docs.spring.io/spring-boot/reference/web/servlet.html) for web integration.

## Source links

- [Student.java](src/main/java/com/practice/thymeleafpractical/Student.java)
- [StudentController.java](src/main/java/com/practice/thymeleafpractical/controller/StudentController.java)
- [AboutController.java](src/main/java/com/practice/thymeleafpractical/controller/AboutController.java)
- [students.html](src/main/resources/templates/students.html)
- [about.html](src/main/resources/templates/about.html)

## Related study guides

- [MVC binding and templates](../docs/spring-mvc-binding.md)
- [Spring MVC request lifecycle](../docs/spring-mvc-lifecycle.md)
- [Spring Boot lifecycle](../docs/spring-boot-lifecycle.md)
- [Testing](../docs/testing.md)

## Getting started

Build tooling: Maven. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./mvnw test` or `.\mvnw.cmd test` on Windows if the wrapper is present. Otherwise use `mvn test` with Maven installed. For web applications, run the application entry point in your IDE or deploy the configured web application to a compatible servlet container.

Build check: `./mvnw test` (Windows: `.\mvnw.cmd test`).
