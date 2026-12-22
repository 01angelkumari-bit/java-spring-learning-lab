# Spring Boot JSP basics

A minimal Spring Boot web application with a JSP view.

## Concepts

Spring Boot can start a Spring web application with an embedded servlet container. The application entry point calls `SpringApplication.run`, which creates the application context and applies auto-configuration based on the available dependencies and settings.

### MVC view resolution

The `MainController` maps `/home` and returns the logical name `home`. The configured JSP prefix and suffix connect that name to a JSP view. A JSP is rendered on the server into an HTTP response.

```java
@Controller
public class MainController {
    @RequestMapping("/home")
    public String home() {
        return "home";
    }
}
```

### Configuration and packaging

`application.properties` contains application and view settings. JSP support depends on the servlet container, build packaging and the location of the JSP files. Check the Maven configuration and the chosen runtime when deploying.

## Walk through the code

1. Read `SpringBootBasicsApplication` and find the application package.
2. Open `MainController` and follow the `/home` mapping.
3. Compare the view prefix and suffix in `application.properties` with `home.jsp`.
4. Start the application and request `/home` on the configured port.

## Worked example

Request `/home` after starting the application. The controller returns `home`. The configured view prefix and suffix identify `/WEB-INF/views/home.jsp`, which renders the welcome page.

Change the logical view name in a local copy without adding a matching JSP. The application may start successfully while the request fails to render. Restore the name and compare the request outcome. Check the packaging and servlet container when diagnosing JSP rendering.

## Points to remember

- `@SpringBootApplication` combines configuration, auto-configuration and component scanning.
- Place controllers in the application package or a scanned subpackage.
- `@Controller` can return a view name.
- A JSP view needs the matching resolver configuration and container support.
- A successful compilation does not prove that the JSP renders in the chosen packaging.
- The view name, file path and suffix need to agree.

## Check your understanding

**What does `return "home"` mean here?** The MVC view resolver looks for the configured view named home.

**Where does the HTTP port come from?** Boot uses its default unless configuration overrides it.

## Practice

Add an about handler and a matching JSP. Change the view name in a local copy and observe how the resolver locates the file.

## Further reading

Consult the [Spring Boot web reference](https://docs.spring.io/spring-boot/reference/web/servlet.html) for servlet applications and JSP limitations.

## Source links

- [SpringBootBasicsApplication.java](src/main/java/springboot_web/SpringBootBasicsApplication.java)
- [MainController.java](src/main/java/springboot_web/MainController.java)
- [application.properties](src/main/resources/application.properties)
- [home.jsp](src/main/webapp/WEB-INF/views/home.jsp)

## Related study guides

- [MVC binding and templates](../docs/spring-mvc-binding.md)
- [Spring Boot lifecycle](../docs/spring-boot-lifecycle.md)
- [Spring MVC request lifecycle](../docs/spring-mvc-lifecycle.md)

## Getting started

Build tooling: Maven. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./mvnw test` or `.\mvnw.cmd test` on Windows if the wrapper is present. Otherwise use `mvn test` with Maven installed. For web applications, run the application entry point in your IDE or deploy the configured web application to a compatible servlet container.

Build check: `./mvnw test` (Windows: `.\mvnw.cmd test`).
