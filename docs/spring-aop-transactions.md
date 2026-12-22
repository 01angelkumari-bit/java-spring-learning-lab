# Spring AOP and transaction boundaries

## Cross-cutting behavior

Some behavior applies to many operations. Timing, logging and transaction handling are examples. Spring AOP can apply advice to calls that match a pointcut on a managed bean.

## Read a pointcut

The payment exercise uses `execution(* services.PaymentServiceImpl.makePayment(..))`. It matches execution of the named method on the specified class, regardless of return type or argument list.

## Advice types

| Advice | When it runs |
| --- | --- |
| `@Before` | Before the matched call |
| `@AfterReturning` | After normal completion |
| `@AfterThrowing` | After an exception |
| `@After` | After completion in either case |
| `@Around` | Around the call, with control over proceeding |

The example uses before and after advice. Because after advice runs on either outcome, a success-only message would need different advice.

## Proxy behavior

The container can return a proxy that delegates to the target. A call made through the proxy can apply advice. A call from one method to another on the same target usually bypasses the proxy.

## Transactions

Spring can apply transaction management using interception around a managed method. A transaction can begin before the method and commit or roll back after it. The exact behavior depends on transaction configuration and the exception involved.

## Points to remember

- A pointcut selects calls and advice defines the behavior.
- A direct object created with `new` is not automatically proxied.
- Self-invocation can bypass transactional advice.
- A service method is often a useful boundary for related persistence operations.
- Test both normal completion and failure paths.

## Practice and review

Read [Spring AOP](../spring-aop/README.md) and trace the call from the context to the payment method. Predict which advice runs if the method throws. Compare that result with a transaction around a service operation.

Read the [Spring AOP reference](https://docs.spring.io/spring-framework/reference/core/aop.html) and [transaction guide](https://docs.spring.io/spring-framework/reference/data-access/transaction.html).
