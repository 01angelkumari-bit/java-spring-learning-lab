# Spring MVC search

A JSP-based MVC example with a search form and redirect.

## Concepts

Spring MVC handles HTTP requests through a dispatcher and controller methods. A controller can return a logical view name, a redirect or a response body depending on its annotations and return type.

### Request mapping

`@RequestMapping` associates a path with a handler. The example maps `/home` and a GET request to `/search`. `@RequestParam("keyword")` binds the query parameter to a Java argument.

### Views and redirects

Returning `home` asks the configured view resolver to locate a view. A `RedirectView` sends a redirect response so the browser makes another request. The search handler returns home when the keyword is blank and builds a Google search URL for a nonblank keyword.

```java
@RequestMapping(path = "/search", method = RequestMethod.GET)
public RedirectView search(@RequestParam("keyword") String keyword) {
    // The project chooses a destination from the keyword.
    return new RedirectView("/home");
}
```

The snippet shows the handler signature and a simplified destination. Read the actual controller for the complete behavior.

## Walk through the code

1. Open `SearchController.java` and identify the two mappings.
2. Inspect `index.jsp` and `WEB-INF/views/home.jsp` for the view and form.
3. Follow a request such as `/search?keyword=java` through the controller.
4. Check the servlet and view configuration in the project before deploying to a compatible container.

## Worked example

For `/search?keyword=java`, Spring binds the value of `keyword` to the handler argument. The controller constructs a Google search destination and returns a redirect view. The browser then requests that destination.

For a whitespace-only keyword, the handler returns a redirect to home. Compare the response flow with `/home`, which returns a logical view name. Try a keyword containing spaces and consider how URL encoding affects the destination.

## Points to remember

- A query parameter belongs to the request URL.
- A view name is resolved using the application's view configuration.
- A redirect causes a new browser request.
- `String.isBlank()` also recognizes whitespace-only strings.
- Required request parameters can cause binding errors when absent.
- URL query values need proper encoding when constructing a destination.

## Check your understanding

**Why does a redirect change the browser URL?** The browser follows the location in the redirect response.

**Where would a page title be passed?** A controller can add it to a `Model` for a rendered view.

## Practice

Add a model attribute to the home handler and display it in the JSP. Try a blank keyword and one containing spaces, and compare the resulting request flow.

## Further reading

The [Spring MVC annotated controller guide](https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html) covers mappings, arguments and return values.

## Source links

- [SearchController.java](src/main/java/spring_webapp/controller/SearchController.java)
- [home.jsp](src/main/webapp/WEB-INF/views/home.jsp)
- [web.xml](src/main/webapp/WEB-INF/web.xml)

## Related study guides

- [MVC binding and templates](../docs/spring-mvc-binding.md)
- [Spring MVC request lifecycle](../docs/spring-mvc-lifecycle.md)

## Getting started

Build tooling: Maven. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./mvnw test` or `.\mvnw.cmd test` on Windows if the wrapper is present. Otherwise use `mvn test` with Maven installed. For web applications, run the application entry point in your IDE or deploy the configured web application to a compatible servlet container.

Build check: `mvn test`.

## Local database configuration

Some examples require MySQL. Configure a local database before running the relevant examples. Replace `YOUR_DATABASE`, `YOUR_DB_USER` and `YOUR_DB_PASSWORD` in the relevant local XML configuration. Spring Boot properties accept `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` where configured. Java data-source examples use the username and password environment variables. Keep local credentials out of commits.
