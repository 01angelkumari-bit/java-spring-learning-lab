# Spring AOP

A small payment service example for exploring cross-cutting concerns.

## Concepts

Aspect-oriented programming (AOP) separates behavior that applies across multiple operations. Logging and timing are common examples. The payment service in this exercise supplies the business operation, while an aspect prints messages around it.

### Vocabulary

- A **join point** is a point in execution. Spring AOP primarily supports method execution join points.
- A **pointcut** selects join points using an expression.
- **Advice** is the behavior executed at a selected join point.
- An **aspect** groups advice and pointcut definitions.
- A **proxy** intercepts calls to a managed target and applies matching advice.

### Reading the expression

The expression `execution(* services.PaymentServiceImpl.makePayment(..))` selects execution of a method named `makePayment` on the specified class. The first asterisk allows any return type. The two dots inside the parentheses allow any number of parameters.

### Advice order

`@Before` runs before the target method. `@After` runs when the matched execution finishes, including when it throws. If a message should appear only on success, `@AfterReturning` expresses that intent. `@AfterThrowing` handles the exceptional outcome.

```java
@Before("execution(* services.PaymentServiceImpl.makePayment(..))")
public void printBefore() {
    System.out.println("payment started");
}
```

## Walk through the code

1. Read `services/PaymentService.java` and its implementation.
2. Inspect `aop/MyAspect.java` for the pointcut and two advice methods.
3. In `config.xml`, find `aspectj-autoproxy` and the two bean definitions.
4. Follow `aop/App.java` as it retrieves the service from the context and calls it.

## Worked example

Start with the `paymentService` bean in `config.xml`. The AOP configuration enables proxy creation and registers `MyAspect`. The main class retrieves the service from the context before calling `makePayment()`.

Predict the message order. The before advice runs first, the service runs next, and the after advice runs on completion. If the service throws, after advice still runs. A success-only message would use `@AfterReturning`.

## Points to remember

- Advice applies when the call passes through the Spring proxy.
- A direct call from one target method to another on the same object usually bypasses proxy interception.
- A matching pointcut is necessary for advice to run.
- The example's after message says payment is done. Its `@After` advice also runs after an exception.
- Keep business logic in the service and cross-cutting behavior in the aspect.

## Check your understanding

**Why does creating the service with `new` change the behavior?** The object is outside the container's proxy mechanism.

**When would you use `@Around`?** When advice needs to control invocation or measure the complete call. It must explicitly proceed if the target should run.

## Practice

Add a second service method and predict whether the existing pointcut matches it. Then add timing advice around the payment operation in a local copy and compare the output.

## Further reading

The [Spring AOP guide](https://docs.spring.io/spring-framework/reference/core/aop.html) explains proxies, pointcuts and advice.

## Source links

- [MyAspect.java](src/main/java/aop/MyAspect.java)
- [PaymentServiceImpl.java](src/main/java/services/PaymentServiceImpl.java)
- [config.xml](src/main/resources/config.xml)

## Related study guides

- [Spring bean configuration](../docs/spring-bean-configuration.md)
- [AOP and transactions](../docs/spring-aop-transactions.md)
- [Spring dependency injection](../docs/spring-dependency-injection.md)

## Getting started

Build tooling: Maven. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./mvnw test` or `.\mvnw.cmd test` on Windows if the wrapper is present. Otherwise use `mvn test` with Maven installed. For web applications, run the application entry point in your IDE or deploy the configured web application to a compatible servlet container.

Build check: `mvn test`.
