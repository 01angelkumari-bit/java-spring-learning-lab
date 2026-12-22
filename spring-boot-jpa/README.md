# Spring Boot JPA

A Gradle-based Spring Boot persistence example with a User entity and repository.

## Concepts

Spring Data JPA creates repository implementations for persistent entities. This project uses a `User` entity and a `UserRepository` extending `CrudRepository<User, Integer>`. The generic arguments identify the entity and its ID type.

### CRUD operations

`save` persists a new entity or merges an existing one according to its state. `findById` returns an `Optional` because the record may not exist. `findAll` on this repository returns an iterable. `count` returns the number of records.

### Derived queries

Spring Data can derive a query from a method name. The repository includes equality, combined predicates, text matching, ordering and ID comparisons.

```java
List<User> findByNameAndEmail(String name, String email);
List<User> findByNameContainingOrderByNameAsc(String name);
```

The method names refer to Java entity properties. A property rename can therefore require a repository change.

### Declared queries

`@Query` defines a query explicitly. JPQL uses entity and property names. A native query uses database SQL and table names. Named parameters are bound with `@Param` in this example.

Update and delete queries use `@Modifying` with a transaction. The returned integer reports affected rows. Bulk operations can leave already-loaded entities out of date in the persistence context.

## Walk through the code

1. Read `User.java` for identity and field mapping.
2. Group the methods in `UserRepository` into derived, JPQL, native and modifying queries.
3. Follow `SpringBootJspPracticeApplication` as it obtains the repository, saves records and reads the count.
4. Notice that the entry point writes records on startup. Use a disposable local database for this exercise.

## Worked example

Read `findByNameAndEmail` as two predicates joined by AND. Compare it with `findByNameOrEmail` and the explicit JPQL query for name and email. The method names refer to entity properties.

The application entry point saves users on startup and prints a count. Use a disposable database for this exercise. Compare the count before and after a run. For `updateName`, the returned integer reports affected rows, including zero for an unknown ID.

## Points to remember

- Repository method names must match entity properties.
- Use `Optional` to represent a missing result from `findById`.
- JPQL targets entities. Native SQL targets database structures.
- Modifying queries need an appropriate transaction boundary.
- A database table named `user` can behave differently across database engines. Check the actual schema when using the native query.
- This project uses Jakarta persistence conventions and a Gradle build.

## Check your understanding

**When is a derived query useful?** When a short method name clearly expresses a property predicate.

**Why can a bulk update leave stale data?** It can change database rows without updating entity instances already held in the persistence context.

## Practice

Call a derived query with a known name and an absent name. Compare it with the JPQL version. Add a test for an update affecting zero rows.

## Further reading

Read the [Spring Data JPA query methods guide](https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html) and [repository query keywords](https://docs.spring.io/spring-data/jpa/reference/repositories/query-keywords-reference.html).

## Source links

- [User.java](src/main/java/springboot_jsp/practice/User.java)
- [UserRepository.java](src/main/java/springboot_jsp/practice/UserRepository.java)
- [SpringBootJspPracticeApplication.java](src/main/java/springboot_jsp/practice/SpringBootJspPracticeApplication.java)
- [build.gradle](build.gradle)

## Related study guides

- [Spring Data JPA queries](../docs/spring-data-queries.md)
- [JDBC, Hibernate and JPA](../docs/persistence.md)
- [Spring Boot lifecycle](../docs/spring-boot-lifecycle.md)
- [Testing](../docs/testing.md)

## Getting started

Build tooling: Gradle. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./gradlew test` or `.\gradlew.bat test` on Windows. Run the application entry point in your IDE to start the application.

Build check: `./gradlew test` (Windows: `.\gradlew.bat test`).

## Local database configuration

Some examples require MySQL. Configure a local database before running the relevant examples. Replace `YOUR_DATABASE`, `YOUR_DB_USER` and `YOUR_DB_PASSWORD` in the relevant local XML configuration. Spring Boot properties accept `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` where configured. Java data-source examples use the username and password environment variables. Keep local credentials out of commits.
