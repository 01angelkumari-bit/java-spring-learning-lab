# Spring bean configuration patterns

## Constructor arguments

The constructor example defines a `person1` bean in XML. Spring selects a constructor using the supplied argument types. Required dependencies can be passed through the constructor alongside scalar values.

```xml
<bean id="reportService" class="example.ReportService">
    <constructor-arg ref="reportRepository"/>
</bean>
```

This illustrative definition assumes a matching repository bean and constructor exist.

## Properties and references

A property can receive a value or another bean. Spring uses a setter for a standard XML property assignment. A reference connects the object graph, while a literal can be converted to a supported target type.

```xml
<property name="city" value="Example City"/>
<property name="repository" ref="reportRepository"/>
```

## Collections

XML can describe lists, sets and maps. A list preserves order and can contain duplicates. A set represents unique values. A map associates keys with values. The project includes collection injection examples in `collections_config.xml` and `stand_alone_collection.xml`.

## Autowiring

By-name XML autowiring matches a property name. By-type wiring searches for a compatible type. Explicit references make the intended dependency clear when several beans share a type. Annotation-based injection can use qualifiers to select a candidate.

## Java configuration

`@Configuration` classes can declare `@Bean` methods. Component scanning discovers classes marked with stereotypes such as `@Component`. The project also uses an annotation application context in its Java configuration example.

## Lifecycle

Initialization callbacks run after dependencies are populated. Destruction callbacks run as the context closes for managed scopes that support them. A shutdown hook can request context closure when the JVM exits.

## Points to remember

- Constructor arguments establish required state at creation.
- A property reference resolves to another managed object.
- An XML resource name must match the file on the classpath.
- A bean retrieved by type must have an unambiguous candidate.
- Standalone application contexts should be closed after use.

## Practice and review

Compare the XML files in [Spring Core](../spring-core-di/README.md). Draw the dependencies for one constructor example and one collection example. Explain what changes if a second bean of the same type is registered.

Read the [Spring container reference](https://docs.spring.io/spring-framework/reference/core/beans.html).
