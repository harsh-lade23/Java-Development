# JDBC Part 2 - Executing SQL Queries and Processing Results

In the previous chapter, we learned how to establish a connection between a Java application and a database.

Once the connection is established, the next step is to execute SQL queries and process the returned results.

---

# JDBC Workflow So Far

```
Java Application
        │
        ▼
Load JDBC Driver
        │
        ▼
Establish Connection
        │
        ▼
Create Statement
        │
        ▼
Execute SQL Query   ← (Current Chapter)
        │
        ▼
Process Result
        │
        ▼
Close Resources
```

---

# Executing SQL Queries

JDBC provides different methods to execute different types of SQL statements.

| SQL Query Type | JDBC Method |
|---------------|-------------|
| SELECT | executeQuery() |
| INSERT | executeUpdate() |
| UPDATE | executeUpdate() |
| DELETE | executeUpdate() |
| CREATE | executeUpdate() |
| DROP | executeUpdate() |
| ALTER | executeUpdate() |
| Unknown SQL | execute() |

Choosing the correct method is important because each method returns a different type of result.

---

# 1. executeUpdate()

## What is executeUpdate()?

`executeUpdate()` is used to execute SQL statements that **modify the database** but **do not return rows**.

It is commonly used for:

- INSERT
- UPDATE
- DELETE
- CREATE TABLE
- DROP TABLE
- ALTER TABLE

Unlike `executeQuery()`, it does **not** return a `ResultSet`.

Instead, it returns an integer representing the number of rows affected.

---

## Syntax

```java
int rowsAffected = statement.executeUpdate(sqlQuery);
```

---

## Return Type

```java
int
```

The returned integer represents the number of rows affected by the SQL statement.

Example:

| Returned Value | Meaning |
|---------------|---------|
| 5 | Five rows were modified |
| 1 | One row modified |
| 0 | No rows modified (or DDL statement like CREATE TABLE) |

---

## Example 1 - INSERT Query

```java
String query =
        "INSERT INTO studentInfo(id, name, sname, sage) " +
        "VALUES(2, 'Mohit', 'Yadav', 26)";

int result = statement.executeUpdate(query);

if(result > 0){
    System.out.println(result + " row(s) inserted successfully.");
}
else{
    System.out.println("No rows were affected.");
}
```

---

## Example 2 - UPDATE Query

```java
String query =
        "UPDATE studentInfo SET sage = 27 WHERE id = 2";

int result = statement.executeUpdate(query);

System.out.println(result + " row(s) updated.");
```

---

## Example 3 - DELETE Query

```java
String query =
        "DELETE FROM studentInfo WHERE id = 2";

int result = statement.executeUpdate(query);

System.out.println(result + " row(s) deleted.");
```

---

## Example 4 - CREATE TABLE

```java
String query = """
CREATE TABLE Student(
    id INT PRIMARY KEY,
    name VARCHAR(50)
)
""";

int result = statement.executeUpdate(query);

System.out.println(result);
```

Output

```
0
```

### Why does it return 0?

Because `CREATE TABLE` changes the database structure but does not affect any rows.

---

# Internal Working

```
Java Application
        │
        ▼
Statement
        │
executeUpdate(sql)
        │
        ▼
Database
        │
Executes SQL
        │
        ▼
Returns Number of Rows Affected
```

---

# When should we use executeUpdate()?

Use it whenever your SQL statement modifies the database.

Examples:

- INSERT
- UPDATE
- DELETE
- CREATE
- ALTER
- DROP

Do **not** use it for SELECT queries.

---

# Common Mistakes

## ❌ Wrong

```java
statement.executeUpdate(
        "SELECT * FROM studentInfo"
);
```

A SELECT query returns rows.

Use `executeQuery()` instead.

---

## ❌ Wrong

```java
ResultSet rs =
        statement.executeUpdate(query);
```

`executeUpdate()` returns an integer, not a `ResultSet`.

---

## Interview Questions

### Why does executeUpdate() return an int?

Because after executing the SQL statement, the database tells JDBC how many rows were affected.

---

### Can executeUpdate() execute CREATE TABLE?

Yes.

It returns `0` because no rows are modified.

---

### Can executeUpdate() execute SELECT?

No.

SELECT queries should always be executed using `executeQuery()`.

---

# 2. executeQuery()

## What is executeQuery()?

`executeQuery()` is used to execute SQL statements that **retrieve data** from the database.

It is used only for **SELECT** queries.

Unlike `executeUpdate()`, it returns a `ResultSet` object containing the rows returned by the database.

---

## Syntax

```java
ResultSet resultSet =
        statement.executeQuery(sqlQuery);
```

---

## Return Type

```java
ResultSet
```

A `ResultSet` represents the table returned by the SELECT query.

We will study `ResultSet` in detail later in this chapter.

---

## Example

```java
String query =
        "SELECT * FROM studentInfo";

ResultSet resultSet =
        statement.executeQuery(query);
```

At this point, the query has been executed, but we have **not yet read any data**.

The returned `ResultSet` acts like a cursor positioned **before the first row**.

We'll learn how to move the cursor using `next()` in the ResultSet section.

---

# Internal Working

```
Java Application
        │
        ▼
Statement
        │
executeQuery(sql)
        │
        ▼
Database
        │
Executes SELECT Query
        │
        ▼
Returns ResultSet
```

---

# Common Mistakes

## ❌ Wrong

```java
statement.executeQuery(
        "INSERT INTO Student VALUES(...)"
);
```

`executeQuery()` should only be used with SELECT statements.

---

## ❌ Wrong

```java
int rows =
        statement.executeQuery(query);
```

`executeQuery()` returns a `ResultSet`, not an integer.

---

# Interview Questions

### Why does executeQuery() return a ResultSet?

Because SELECT queries return rows of data, not the number of affected rows.

---

### Can executeQuery() execute UPDATE?

No.

UPDATE queries modify the database and should use `executeUpdate()`.

---

# 3. execute()

## What is execute()?

`execute()` is a general-purpose method that can execute **any SQL statement**.

Unlike `executeQuery()` and `executeUpdate()`, it does not know in advance whether the SQL statement will return data or simply modify the database.

Therefore, it returns a boolean value.

---

## Syntax

```java
boolean hasResult =
        statement.execute(sqlQuery);
```

---

## Return Type

```java
boolean
```

| Returned Value | Meaning |
|---------------|---------|
| true | SQL returned a ResultSet (usually SELECT) |
| false | SQL returned an update count or no result |

---

## Example

```java
boolean result =
        statement.execute(
                "SELECT * FROM studentInfo"
        );

System.out.println(result);
```

Output

```
true
```

---

```java
boolean result =
        statement.execute(
                "DELETE FROM studentInfo WHERE id = 5"
        );

System.out.println(result);
```

Output

```
false
```

---

## When should we use execute()?

It is useful when the SQL statement is not known beforehand.

For example:

- Database tools
- SQL editors
- Admin panels
- Dynamic SQL execution

In most application code, `executeQuery()` and `executeUpdate()` are preferred because they are more specific and make the code easier to understand.

---

# Comparison of Query Execution Methods

| Method | Used For | Returns |
|---------|----------|----------|
| executeQuery() | SELECT | ResultSet |
| executeUpdate() | INSERT, UPDATE, DELETE, CREATE, ALTER, DROP | int |
| execute() | Any SQL | boolean |

---

# Quick Revision

| Method | Query Type | Return Type |
|---------|------------|-------------|
| executeQuery() | SELECT | ResultSet |
| executeUpdate() | INSERT, UPDATE, DELETE, DDL | int |
| execute() | Any Query | boolean |

---

# Interview Questions

1. What is the difference between executeQuery() and executeUpdate()?
2. Why does executeUpdate() return an integer?
3. What does executeQuery() return?
4. Can executeQuery() execute INSERT statements?
5. Can executeUpdate() execute SELECT statements?
6. What is execute() used for?
7. Why does execute() return a boolean?
8. Which method would you use for CREATE TABLE?
9. Which method would you use for SELECT?
10. Which method would you use for DELETE?