# Hibernate entity mapping

A Hibernate example using Student and certificate entities with MySQL.

## Concepts

Hibernate maps Java objects to relational data. An entity has an identity and a persistence mapping. A session tracks entities and communicates with the database through the configured connection.

### Mapping an entity

`@Entity` marks a persistent class. `@Table` names the table, `@Id` identifies the primary key and `@GeneratedValue` describes key generation. `@Column` can describe column names and characteristics.

### Relationships

The `certificate` entity has a `@ManyToOne` reference to a student. Its `@JoinColumn` identifies the foreign-key column. The student has the inverse `@OneToMany` collection with `mappedBy = "student"`.

The owning side controls the relationship's foreign key. In a bidirectional association, keep both Java sides consistent when adding or removing children.

### Cascading and fetching

The student collection uses cascade all and orphan removal. Cascading propagates selected persistence operations to children. Orphan removal can delete a child removed from the relationship. Lazy fetching can defer loading the collection until it is accessed.

### Transactions and sessions

A transaction groups changes that should commit together. The example opens a session, begins a transaction, persists a student and commits. Its exception path attempts rollback and its finally block closes the session.

## Walk through the code

1. Compare `Student.java` and `certificate.java` and identify the owning side.
2. Read `hibernate_utility.java` to see how a session factory supplies sessions.
3. Trace the transaction in `App.main`.
4. Review `getById`, `updateStudent` and `deleteStudent`. The update method currently retrieves and commits without changing fields, so it is a useful exercise to complete.

## Worked example

In `Student`, the certificate collection uses `mappedBy = "student"`. In `certificate`, the student field carries the join column. Draw the two tables and mark the foreign key on the certificate side.

Follow `App.main` from opening a session to beginning and committing a transaction. The current main persists a student. The update helper retrieves an entity without changing it. To practice dirty checking, change a field on the managed student before committing in a local copy.

## Points to remember

- An entity identifier distinguishes records in the persistence context.
- A session factory is typically reused. A session has a shorter lifecycle.
- Changes to managed entities can be detected and flushed by Hibernate.
- Accessing a lazy association after closing the session can fail.
- A rollback does not undo changes already committed by an earlier transaction.
- The configuration uses local MySQL settings that must be supplied before running.

## Check your understanding

**What does `mappedBy` identify?** The field on the other entity that owns the relationship.

**Why close a session?** It releases resources associated with the persistence context.

## Practice

Complete the update method by changing a retrieved student's name before commit. Add a certificate to a student in a local test and inspect the resulting foreign key.

## Further reading

The [Hibernate ORM user guide](https://docs.hibernate.org/stable/orm/userguide/html_single/) covers mappings, associations and persistence contexts.

## Source links

- [Student.java](src/main/java/hibernate_entity/Student.java)
- [certificate.java](src/main/java/hibernate_entity/certificate.java)
- [hibernate_utility.java](src/main/java/hibernate_util/hibernate_utility.java)
- [App.java](src/main/java/hibernate_entity/App.java)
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
