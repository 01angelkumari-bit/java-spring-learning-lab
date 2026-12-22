# Testing the learning projects

## Levels of testing

A unit test exercises a small piece of behavior with controlled collaborators. An integration test checks how components work together. A web test can exercise request mapping and response handling. A context test verifies that the application context can start under its test configuration.

## Arrange, act and assert

Arrange the inputs and collaborators, invoke the behavior, then assert the expected outcome. A useful test name describes the scenario and result.

```java
@Test
void studentKeepsItsName() {
    Student student = new Student();
    student.setName("Sam");
    assertEquals("Sam", student.getName());
}
```

This illustrative JUnit-style test assumes a student class with the shown accessors. Imports and the package depend on the selected project.

## Web and persistence tests

For a controller, test mapping, input binding, response status and view or body. For a repository, test against a suitable database and verify both matching and empty results. Database integration tests need isolated data and a repeatable setup.

## Build checks

Maven projects can run tests with `mvn test` or the wrapper when present. Gradle projects use the `test` task. A compile check verifies source compatibility. It does not establish that database connections, templates or runtime configuration work.

## Points to remember

- A test should fail when the behavior it describes breaks.
- Avoid relying on the order of independent tests.
- Check missing records and empty collections as well as successful cases.
- Context tests can require external configuration.
- The Thymeleaf project has an existing context test. Other exercises have different test coverage.

## Practice and review

Add a test for a service returning a missing record. Add a web test for a controller's successful response. Explain which test requires a running database and which can use a controlled collaborator.

Read the [Spring testing reference](https://docs.spring.io/spring-framework/reference/testing.html) and [Spring Boot testing guide](https://docs.spring.io/spring-boot/reference/testing/).
