# Spring Data JPA query methods

## Derived query names

Spring Data parses a repository method name into a subject and a predicate. In `findByNameAndEmail`, `find` is the subject, and `NameAndEmail` describes two property conditions. The entity must expose the corresponding properties.

| Method in the project | Meaning |
| --- | --- |
| `findByEmail` | Match the email |
| `findByNameOrEmail` | Match either value |
| `findByNameContaining` | Match text within the name |
| `findByNameStartingWith` | Match a prefix |
| `findByNameIgnoreCase` | Compare without case distinctions where supported |
| `findByIdBetween` | Match IDs in a range |
| `findByIdIn` | Match IDs from a supplied list |
| `findByNameIsNull` | Find rows with no name |
| `findByNameContainingOrderByNameAsc` | Filter by text and order by name |

Check the database's collation when interpreting case and text ordering. The repository also includes ending, greater-than, less-than and descending-order variants.

## Declared JPQL

```java
@Query("select u from User u where u.name = :name")
List<User> searchByName(@Param("name") String name);
```

JPQL refers to the entity name and Java properties. The named parameter connects the method argument to the query. The project also declares combined predicates and ordering.

## Native SQL

The native query uses `nativeQuery = true` and a table name. Its SQL must match the actual database schema. Table naming and reserved words can vary by database, so check the generated schema before using it.

## Modifying queries

```java
@Modifying
@Transactional
@Query("update User u set u.name = :name where u.id = :id")
int updateName(@Param("id") Integer id, @Param("name") String name);
```

The method returns an affected-row count. A zero count can mean the ID did not match a record. Bulk changes can leave managed objects stale until the persistence context is cleared or refreshed.

## Points to remember

- Derived names are checked against entity properties.
- A collection return type can represent zero or many matches.
- `findById` returns an `Optional` for a possibly missing entity.
- JPQL and native SQL use different naming layers.
- Modifying queries need a transaction and an explicit outcome for zero rows.

## Practice and review

Compare the derived name search and the JPQL search in [UserRepository](../spring-boot-jpa/src/main/java/springboot_jsp/practice/UserRepository.java). Add an empty-result test. Explain why changing a Java property name affects the derived method and JPQL query.

See the [Spring Data JPA query methods reference](https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html).
