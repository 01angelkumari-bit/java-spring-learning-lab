# Spring JDBC and SQL mapping

## Connection flow

The data source supplies a JDBC connection. `JdbcTemplate` obtains and releases resources around operations and participates in Spring-managed transactions when configured. The application supplies SQL and maps results.

## Reading rows

A `RowMapper` receives the result set positioned at the current row. It returns one object. The template invokes it for each row.

```java
RowMapper<Student> mapper = (rs, rowNum) -> {
    Student student = new Student();
    student.setId(rs.getInt("id"));
    student.setName(rs.getString("name"));
    student.setCity(rs.getString("city"));
    return student;
};
List<Student> students = jdbcTemplate.query(
    "select id, name, city from student", mapper);
```

This illustrative query assumes a table with those columns. The project also demonstrates mapping by column position.

## Writing rows

```java
int changed = jdbcTemplate.update(
    "update student set city = ? where id = ?", city, id);
```

The question marks represent bound values. The return value reports the number of affected rows. A DAO can translate this result into an application-level outcome.

## Query results

Use a list-returning query when zero or many rows are valid. A single-object query expects exactly one result and can raise an exception for an unexpected count. Decide how the DAO should represent a missing record.

## Transactions

Suppose an operation inserts a student and records a related enrollment. If both must succeed, place them within one transaction. An error should cause the transaction to roll back according to its configured rules.

## Points to remember

- Keep SQL and mapper column names in agreement.
- Bind values through template parameters.
- A row mapper should map the current row without advancing the result set.
- Test with zero, one and multiple matching rows.
- Keep connection configuration local to the environment.

## Practice and review

In [Spring JDBC](../spring-jdbc/README.md), find the DAO implementation that uses a row mapper. Add a city query and predict the result for an unknown city. Explain how two writes can be grouped in a transaction.

Read the [Spring JDBC reference](https://docs.spring.io/spring-framework/reference/data-access/jdbc.html).
