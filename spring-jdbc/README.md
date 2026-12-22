# Spring JDBC

Student data-access examples using JdbcTemplate and DAO classes.

## Concepts

Spring JDBC reduces repetitive JDBC work while keeping SQL visible. `JdbcTemplate` manages common resource handling and translates JDBC exceptions into Spring's data-access exception hierarchy.

### Data source and template

A `DataSource` supplies connections. A `JdbcTemplate` uses it to execute statements and process results. The project contains XML configurations and a Java configuration class in the third DAO example.

### Updates and queries

`update` returns the number of affected rows for insert, update and delete statements. Query methods return mapped results. A `RowMapper` converts the current result-set row into a Java object.

```java
List<Student> students = jdbcTemplate.query(
    "select id, name, city from student",
    (rs, rowNum) -> new Student(
        rs.getInt("id"), rs.getString("name"), rs.getString("city"))
);
```

This is an illustrative mapping. The project uses setter-based mapping in its `RowMapperImp` classes. The constructor in this snippet would need to be defined for this form.

### Data access objects

A DAO groups persistence operations behind an interface. The application calls methods such as insert or find, while the implementation contains SQL and mapping code. This makes the boundary easier to understand and test.

## Walk through the code

1. Compare `spring_jdbc_part1` with the DAO packages.
2. Follow `StudentDaoImp` from a method call to its SQL statement.
3. Inspect `RowMapperImp` and match the selected columns to the student fields.
4. Read `spring_jdbc_part3_dao/jdbc_config.java` to see the data source, template and DAO assembled as beans.

## Worked example

The DAO's insert statement has three placeholders for ID, name and city. Match the argument order in `JdbcTemplate.update` with the column order. The update statement uses name and city before the ID in its condition.

For a local table with an existing ID, query the student and compare the mapped fields. Then try an ID with no matching row and inspect the DAO's behavior. The result depends on the query method and its handling of an empty result.

## Points to remember

- Column order matters when a mapper uses numeric indexes.
- Use bound parameters for data values in SQL statements.
- An update count of zero means no row was affected.
- A query expecting one row can fail when the result has a different size.
- Transactions group related changes into one unit of work.
- Configure the local MySQL connection before running the examples.

## Check your understanding

**Why use a RowMapper?** It keeps conversion of each result row separate from the query call.

**What does the update count tell you?** How many rows the statement affected. It does not by itself return the updated object.

## Practice

Add a query that finds students by city. Test an empty result and multiple matching rows. Compare the mapper's column indexes with named column access.

## Further reading

Read the [Spring JDBC reference](https://docs.spring.io/spring-framework/reference/data-access/jdbc.html) for template operations and transaction integration.

## Source links

- [StudentDao.java](src/main/java/spring_jdbc_part1_dao/StudentDao.java)
- [StudentDaoImp.java](src/main/java/spring_jdbc_part1_dao/StudentDaoImp.java)
- [RowMapperImp.java](src/main/java/spring_jdbc_part2_dao/RowMapperImp.java)
- [jdbc_config.java](src/main/java/spring_jdbc_part3_dao/jdbc_config.java)

## Related study guides

- [Spring JDBC mapping](../docs/spring-jdbc.md)
- [JDBC, Hibernate and JPA](../docs/persistence.md)

## Getting started

Build tooling: Maven. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./mvnw test` or `.\mvnw.cmd test` on Windows if the wrapper is present. Otherwise use `mvn test` with Maven installed. For web applications, run the application entry point in your IDE or deploy the configured web application to a compatible servlet container.

Build check: `mvn test`.

## Local database configuration

Some examples require MySQL. Configure a local database before running the relevant examples. Replace `YOUR_DATABASE`, `YOUR_DB_USER` and `YOUR_DB_PASSWORD` in the relevant local XML configuration. Spring Boot properties accept `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` where configured. Java data-source examples use the username and password environment variables. Keep local credentials out of commits.
