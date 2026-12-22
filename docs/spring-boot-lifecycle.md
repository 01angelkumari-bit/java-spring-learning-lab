# Spring Boot configuration and application lifecycle

## Application startup

`SpringApplication.run` creates and refreshes an application context. The application class commonly carries `@SpringBootApplication`, which enables configuration, auto-configuration and component scanning.

Auto-configuration responds to available dependencies and existing beans. For example, a web starter brings the dependencies used to configure a servlet application. A data starter can trigger data-source configuration when the required conditions are met.

## Configuration sources

Properties can be supplied in `application.properties`, environment variables or command-line arguments. Profiles allow groups of settings to be selected for different environments. Check the effective configuration when values come from several sources.

```properties
spring.application.name=learning-lab
server.port=8080
```

These illustrative settings name the application and choose its HTTP port. The data examples use local database settings that must be supplied before running.

## Component scanning

Boot normally scans the package containing the application class and its subpackages. A controller outside that tree may not be discovered. Explicit scanning can change the boundary.

## Build and run

Maven and Gradle resolve dependencies and run compilation and tests. The examples use independent builds. Open one project folder at a time in IntelliJ and select a compatible JDK.

## Development feedback

DevTools can restart the application when compiled classpath files change. Build the project after editing source files. Check the application log for a completed restart before refreshing the browser.

## Points to remember

- A starter groups dependencies for a use case.
- Auto-configuration is conditional on the application environment.
- An explicit bean can cause some default configuration to back off.
- Keep local configuration separate from shared source files.
- Compilation, context startup and a successful HTTP response are separate checks.

## Practice and review

Run the DevTools example and change the response for `/add`. Compare the startup log before and after compilation. Then open the Thymeleaf project and identify its starter dependencies. Explain why adding a dependency can change the beans created at startup.

See [DevTools](../spring-boot-devtools/README.md), [the data starter](../spring-boot-data-starter/README.md) and the [Spring Boot reference](https://docs.spring.io/spring-boot/reference/).
