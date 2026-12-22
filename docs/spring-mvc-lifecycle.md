# Spring MVC request and view lifecycle

## Follow a request

1. The servlet container receives the HTTP request.
2. Spring's `DispatcherServlet` delegates to a handler mapping.
3. A handler adapter invokes the selected controller method with resolved arguments.
4. The controller returns a view name, response body or other supported result.
5. A view resolver and renderer, or an HTTP message converter, produces the response.

## Mapping inputs

Use path variables for parts of the path, request parameters for query or form values and model attributes for grouped form fields. A request body is commonly converted from JSON into a Java object. Conversion and binding can fail when input does not match the target type.

```java
@GetMapping("/students/{id}")
public String student(@PathVariable int id, Model model) {
    model.addAttribute("studentId", id);
    return "student";
}
```

This illustrative handler passes an ID to a view named student. The view must be available to the configured resolver.

## Views and redirects

A logical view name can resolve to a JSP or Thymeleaf template. A redirect instructs the browser to make a new request. A model prepared for the current request is not automatically available in that new request. Flash attributes can carry short-lived information across a redirect.

## Form handling

Use a model object to represent related fields. Match form field names to its properties. Binding results can expose conversion and validation errors for display. After a successful form submission, a redirect can prevent a refresh from repeating the POST.

## Multipart requests

Multipart forms can contain text fields and files. Spring MVC exposes uploaded content through `MultipartFile`. The workbook handles a file alongside an `UploadUser`; the book API exposes multipart endpoints that return HTTP responses.

## Points to remember

- `@Controller` commonly returns views. `@RestController` applies response-body behavior to methods.
- A view name and a redirect have different request lifecycles.
- A path mapping can also constrain the HTTP method.
- JSP support depends on the servlet container and packaging.
- Thymeleaf reads model attributes while rendering HTML on the server.

## Practice and review

Trace `/home` in the search project, then compare the JSP and Thymeleaf projects. Add a form field and display a binding error in a local copy. Explain why refreshing after a redirect behaves differently from refreshing after a POST.

Explore the [MVC reference](https://docs.spring.io/spring-framework/reference/web/webmvc.html), [MVC workbook](../spring-mvc-workbook/README.md) and [Thymeleaf example](../spring-boot-thymeleaf/README.md).
