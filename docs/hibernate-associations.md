# Entity associations and persistence state

## One-to-many and many-to-one

The student and certificate example models a student with a collection of certificates. Each certificate holds a reference to its student. The certificate's join column represents the foreign key.

```java
@ManyToOne
@JoinColumn(name = "id")
private Student student;
```

The inverse collection uses `mappedBy = "student"` to refer to the Java field on the owning entity.

## Keep both sides consistent

When adding a certificate, assign its student and add it to the student's collection. A helper method on the parent can coordinate both assignments. The owning side controls the database relationship.

## Cascade and orphan removal

Cascade settings determine which persistence operations propagate to related entities. The student collection uses cascade all and orphan removal. Removing a child from that collection can schedule a delete. Understand the intended child lifecycle before changing these settings.

## Managed and detached objects

A managed entity belongs to the current persistence context. Hibernate can detect changes and synchronize them during a flush. Once the context closes, the entity is detached. Access to an uninitialized lazy collection can then fail.

## Transaction flow

Open a session, begin a transaction, change managed state and commit. If an operation fails, roll back as appropriate and close the session. A commit and a flush have different meanings. A flush synchronizes changes, while commit completes the transaction.

## Points to remember

- `mappedBy` names a Java property, not a database column.
- The join column belongs to the owning side.
- Cascades propagate operations. Fetch settings control loading.
- Lazy loading depends on access to a suitable persistence context.
- A detached object is no longer tracked by its former context.

## Practice and review

Compare [Student and certificate mapping](../hibernate-entity-mapping/README.md) with the [book and author API](../spring-boot-book-api/README.md). Draw the tables and foreign keys. Explain what can happen when a child is removed from the student collection.

Read the [Hibernate association guide](https://docs.hibernate.org/stable/orm/userguide/html_single/).
