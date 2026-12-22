# Persistence with JDBC, Hibernate and JPA

## Choose the abstraction

JDBC executes SQL through connections and statements. Spring JDBC handles common resource operations and maps rows through callbacks. Hibernate maps entities to tables and tracks managed state. JPA defines the persistence API used by providers such as Hibernate.

| Approach | Main unit of work | Project |
| --- | --- | --- |
| Spring JDBC | SQL and row mapping | [Spring JDBC](../spring-jdbc/README.md) |
| Hibernate | Session and mapped entities | [Hibernate mapping](../hibernate-entity-mapping/README.md) |
| Spring ORM | Spring-managed persistence integration | [Spring ORM](../spring-orm/README.md) |
| Spring Data JPA | Repository interfaces | [Boot JPA](../spring-boot-jpa/README.md) |

## Entity identity and state

An entity has an identifier. A new object is transient until it becomes associated with a persistence context. A managed entity is tracked by that context. A detached entity has identity but is no longer tracked by the current context.

Changes to managed entities can be synchronized during a flush. A transaction controls whether database changes commit or roll back. A flush alone does not commit the transaction.

## Relationships

For a book with one author, the book can hold a `@ManyToOne` association and the author can hold a `@OneToMany` collection. The side with the join column owns the foreign key. Keep both sides synchronized in Java when maintaining a bidirectional relationship.

Cascade settings propagate specific operations. Orphan removal can delete a child removed from a relationship. Review these settings together with the intended lifecycle of the child.

## Query styles

Derived repository methods describe property predicates. JPQL refers to entities and their properties. Native SQL refers to database tables and columns. The JPA exercise demonstrates all three.

```java
List<User> findByNameContainingOrderByNameAsc(String name);
```

The method expresses a text match and ordering. Exact matching behavior can depend on the database and its collation.

## Transactions

Group related changes into a transaction when they must succeed together. Spring can apply transaction boundaries to managed methods. Bulk update and delete queries can leave previously loaded entities stale in the persistence context.

## Points to remember

- A repository's ID type must match the entity identifier type.
- Lazy associations may need an open persistence context when accessed.
- Repeated loading of related entities can cause many additional queries.
- Use a local disposable database for the exercises that write records.
- The examples include both older `javax.persistence` and newer Jakarta APIs. Match dependencies to the project.

## Practice and review

Trace a student insert through JDBC and then through Hibernate. Explain the owning side of the book-author relationship. Predict what happens if the second operation in a transaction fails, and verify it in a local test.

Read the [Hibernate user guide](https://docs.hibernate.org/stable/orm/userguide/html_single/) and [Spring Data JPA query guide](https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html).
