# Spring container and dependency injection

## From object creation to composition

The container reads bean definitions, creates objects and supplies their dependencies. A bean definition can describe a class, constructor arguments, property values or a factory method. The application context holds the managed objects and provides additional services.

## Configuration styles

XML describes beans and references explicitly. Component scanning discovers annotated classes. Java configuration uses `@Configuration` and `@Bean` methods. These styles can coexist, though a project benefits from a clear convention.

```java
@Configuration
class AppConfig {
    @Bean
    ReportService reportService(ReportRepository repository) {
        return new ReportService(repository);
    }
}
```

This illustrative configuration assumes a `ReportRepository` bean exists. Spring resolves the method parameter when creating the service.

## Choosing an injection style

Constructor injection makes required dependencies explicit and allows final fields. Setter injection can support optional dependencies. Field injection is concise but makes direct construction in a unit test less convenient.

When multiple beans share a type, Spring needs a way to select one. Explicit bean references, `@Qualifier` or a primary candidate can resolve the choice. Check the intended wiring when adding a second implementation.

## Bean lifecycle and scope

The container instantiates a bean, populates dependencies and invokes initialization callbacks. Singleton scope is the default for a bean definition within a container. A singleton bean can be called by multiple threads, so avoid storing request-specific mutable state in it.

Prototype scope creates a new instance when requested from the container. The container does not manage all destruction details for prototype instances. Web scopes depend on a web-aware context.

## Reading the project

Start with `constructor_config.xml` and the matching `Person` class. Compare a literal property with a bean reference in `reference_config.xml`. Then compare the XML autowiring examples and the annotation context in `Spring_config_without_xml`.

## Points to remember

- A bean name and a Java type are different ways to identify a dependency.
- A bean created directly with `new` is outside container management unless explicitly registered.
- Constructor cycles can prevent context creation.
- Component scanning only covers the configured packages.
- Close a standalone context when finished.

## Practice and review

1. Change a constructor argument in an XML exercise and trace the resulting value.
2. Introduce two implementations of one interface and explain how to select one.
3. Explain the difference between an object reference and a scalar property in XML.
4. Describe how a lifecycle callback differs from a constructor.

See [Spring Core dependency injection](../spring-core-di/README.md), the [container overview](https://docs.spring.io/spring-framework/reference/core/beans/basics.html) and the [DI reference](https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html).
