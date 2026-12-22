# Spring Core dependency injection

A collection of Spring container examples using XML and annotations.

## Concepts

Spring's inversion of control container creates and assembles objects called beans. Dependency injection supplies the collaborators an object needs. The container reads configuration metadata from XML or Java annotations and manages the resulting objects.

### Constructor and setter injection

Constructor injection supplies dependencies when the object is created. It makes required collaborators visible in the constructor. Setter injection sets properties after construction and can suit optional or changeable dependencies.

```java
class ReportService {
    private final ReportRepository repository;

    ReportService(ReportRepository repository) {
        this.repository = repository;
    }
}
```

The example is illustrative. The project uses `Person`, `Student`, `Address` and employee examples to explore the same ideas.

### XML values and references

An XML `<property>` can supply a literal value or refer to another bean. Spring converts supported values to the target property type. A constructor argument uses `<constructor-arg>`. Collection definitions can represent lists, sets and maps.

### Autowiring and annotations

XML autowiring by name matches a property name to a bean name. By type it looks for a compatible bean and can be ambiguous when several candidates exist. Annotation-based injection uses metadata such as `@Autowired`. Component scanning can discover `@Component` classes. `@Value` can supply a literal or expression.

### Lifecycle

The container instantiates a bean, populates dependencies and runs initialization callbacks. Destruction callbacks run when the managed context closes for supported scopes. The lifecycle examples use annotations and Spring interfaces to show these hooks.

## Walk through the code

| Package or resource | What to inspect |
| --- | --- |
| `constructor_injection_method` | Compare `Person` with `constructor_config.xml`. |
| `primitive_dtype_inject` | Trace XML property values into `Student`. |
| `reference_dtype_inject` | Follow the reference from one bean to another. |
| `Autowiring_byXML` | Compare name, type and constructor configurations. |
| `collection_dtype_inject` | Look at the collection values in `collections_config.xml`. |
| `life_cycle_method_by_interface` | Follow initialization and destruction callbacks. |
| `life_cycle_method_byAnnotations` | Compare annotation-based callbacks. |
| `Spring_config_without_xml` | Inspect the Java configuration and annotation context. |

Each package is a separate exercise. Some entry points refer to XML files with different capitalization or to a shared configuration. Check the resource name and bean class when running on a case-sensitive system.

## Worked example

Open `constructor_config.xml`. The `person1` bean supplies a string and an integer using constructor arguments. Compare their types and order with the constructors in `constructor_injection_method/Person.java`.

The matching main class creates a classpath XML context and retrieves `person1`. Change one value in a local copy and predict the printed object. Next inspect `reference_config.xml` and identify the property that receives another bean. A reference resolves to an object instance.

## Points to remember

- A bean is an object managed by the container.
- `ApplicationContext` provides access to managed beans and container services.
- `ClassPathXmlApplicationContext` reads XML resources. `AnnotationConfigApplicationContext` accepts annotated configuration classes.
- A bean reference injects an object. A value supplies data.
- Prefer constructor injection for required collaborators in new designs.
- Close standalone contexts to release resources and invoke applicable destruction callbacks.

## Check your understanding

**What is inversion of control?** The container controls object creation and assembly that application code would otherwise perform.

**Why can by-type wiring be ambiguous?** Multiple beans can implement the same interface. A specific qualifier or explicit configuration can identify the intended bean.

## Practice

Choose one XML example and replace a property value with a reference to another bean. Predict the resulting object graph, then run its matching main class. Add an initialization callback and observe when it runs.

## Further reading

Read the [Spring container overview](https://docs.spring.io/spring-framework/reference/core/beans/basics.html) and [dependency injection guide](https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html).

## Source links

- [Person.java](src/main/java/constructor_injection_method/Person.java)
- [constructor_config.xml](src/main/resources/constructor_config.xml)
- [reference_config.xml](src/main/resources/reference_config.xml)
- [collections_config.xml](src/main/resources/collections_config.xml)
- [life_cycle_byInterface.xml](src/main/resources/life_cycle_byInterface.xml)

## Related study guides

- [Spring bean configuration](../docs/spring-bean-configuration.md)
- [Spring dependency injection](../docs/spring-dependency-injection.md)

## Getting started

Build tooling: Maven. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./mvnw test` or `.\mvnw.cmd test` on Windows if the wrapper is present. Otherwise use `mvn test` with Maven installed. For web applications, run the application entry point in your IDE or deploy the configured web application to a compatible servlet container.

Build check: `mvn test`.
