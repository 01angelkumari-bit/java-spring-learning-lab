# Spring ORM

A student DAO example integrating Spring and Hibernate.

## Concepts

Spring ORM integrates object-relational tools with Spring's container and transaction management. This example uses Hibernate's session factory and Spring's `HibernateTemplate` for a student DAO.

### Configuration

The XML configuration creates a data source, a session factory, a transaction manager and a template. Bean references connect these objects. The session factory scans the package containing the entity.

### DAO and transactions

`StudentDao` exposes insert, read, update and delete methods. The template delegates persistence operations to Hibernate. Transaction annotations identify methods that should participate in a transaction when Spring transaction management is enabled.

The transaction boundary matters when several operations must succeed together. Calling a transactional method through the managed proxy lets Spring apply the transaction interceptor.

### Entity identity

`Student` maps to `student_details` and declares an `@Id` field. This example assigns the ID in the application. The DAO retrieves records by that identifier.

## Walk through the code

1. Read `config.xml` from data source through session factory and transaction manager.
2. Inspect `spring_orm_part1/Student.java` for table and identifier mapping.
3. Follow `StudentDao.insert`, `getStudent` and `updateStudent`.
4. Run `spring_orm_part1.App` after configuring MySQL and follow its console menu.

## Worked example

The XML file connects `dataSource` to `sessionFactory`, then connects the factory to `hibernateTemplate`. The `studentDao` bean receives that template. Draw the object graph before starting the console application.

Choose the update option with an existing ID in a disposable database. Follow the DAO's lookup, field changes and update call. Repeat with an absent ID and notice that the DAO skips the update when no student is found.

## Points to remember

- The data source supplies connections and the session factory supplies sessions.
- The transaction manager coordinates transaction boundaries.
- A managed DAO receives its template through dependency injection.
- A missing record can produce a null result. The DAO checks for this before update and delete.
- The example uses the older `javax.persistence` namespace. Match framework and persistence versions when extending it.
- Local database configuration is required for runtime verification.

## Check your understanding

**How does this differ from Spring JDBC?** JDBC code maps SQL rows explicitly. ORM maps entities and tracks their persistence state.

**Why put transactions around a use case?** Related changes can commit or roll back together.

## Practice

Trace an update from the console menu to the DAO. Add a service method that performs two related operations in one transaction and describe what should happen if the second operation fails.

## Further reading

Read the [Spring ORM reference](https://docs.spring.io/spring-framework/reference/data-access/orm.html) and the [transaction management guide](https://docs.spring.io/spring-framework/reference/data-access/transaction.html).

## Source links

- [StudentDao.java](src/main/java/spring_orm_dao/StudentDao.java)
- [Student.java](src/main/java/spring_orm_part1/Student.java)
- [App.java](src/main/java/spring_orm_part1/App.java)
- [config.xml](src/main/resources/config.xml)

## Related study guides

- [Entity associations](../docs/hibernate-associations.md)
- [JDBC, Hibernate and JPA](../docs/persistence.md)
- [AOP and transactions](../docs/spring-aop-transactions.md)

## Getting started

Build tooling: Maven. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./mvnw test` or `.\mvnw.cmd test` on Windows if the wrapper is present. Otherwise use `mvn test` with Maven installed. For web applications, run the application entry point in your IDE or deploy the configured web application to a compatible servlet container.

Build check: `mvn test`.

## Local database configuration

Some examples require MySQL. Configure a local database before running the relevant examples. Replace `YOUR_DATABASE`, `YOUR_DB_USER` and `YOUR_DB_PASSWORD` in the relevant local XML configuration. Spring Boot properties accept `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` where configured. Java data-source examples use the username and password environment variables. Keep local credentials out of commits.
