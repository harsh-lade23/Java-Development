# JDBC Cheat Sheet (Placement & Revision)

---

# What is JDBC?

**JDBC (Java Database Connectivity)** is a standard Java API used to connect Java applications with relational databases like MySQL, PostgreSQL, Oracle, SQL Server, etc.

> JDBC provides a common API, so the Java code remains almost the same for different databases.

---

# JDBC Workflow

```
Load Driver
      ↓
Establish Connection
      ↓
Create Statement / PreparedStatement
      ↓
Execute SQL Query
      ↓
Process ResultSet
      ↓
Close Resources
```

---

# Important JDBC Classes & Interfaces

| Class / Interface | Purpose |
|-------------------|---------|
| DriverManager | Manages JDBC drivers and creates database connections |
| Connection | Represents an active database connection |
| Statement | Executes static SQL queries |
| PreparedStatement | Executes parameterized SQL queries |
| ResultSet | Stores rows returned by SELECT queries |

---

# Driver Registration

```java
Class.forName("com.mysql.cj.jdbc.Driver");
```

**Modern Java:** Usually not required (JDBC 4.0+ automatically loads the driver).

---

# Establish Connection

```java
Connection connection =
DriverManager.getConnection(url,user,password);
```

Returns a `Connection` object.

---

# JDBC URL

```
jdbc:mysql://localhost:3306/jdbclearning
```

| Part | Meaning |
|------|---------|
| jdbc | JDBC Protocol |
| mysql | Database |
| localhost | Host |
| 3306 | Port |
| jdbclearning | Database Name |

---

# Statement

Used for **static SQL queries**.

```java
Statement stmt =
connection.createStatement();
```

Example

```java
ResultSet rs =
stmt.executeQuery(query);
```

### Disadvantages

- SQL Injection
- Slower for repeated queries
- String concatenation

---

# PreparedStatement

Preferred in real-world applications.

```java
PreparedStatement pstmt =
connection.prepareStatement(
"SELECT * FROM Student WHERE id=?"
);
```

Setting values

```java
pstmt.setInt(1,5);
```

Execute

```java
ResultSet rs =
pstmt.executeQuery();
```

### Advantages

- Prevents SQL Injection
- Faster
- Cleaner Code
- Compile Once, Execute Multiple Times

---

# Statement vs PreparedStatement

| Statement | PreparedStatement |
|-----------|-------------------|
| Static Query | Parameterized Query |
| Slower | Faster |
| SQL Injection Possible | Prevents SQL Injection |
| Compiles Every Time | Compiles Once |
| String Concatenation | Uses `?` Placeholders |

---

# Query Execution Methods

| Method | Used For | Returns |
|---------|----------|----------|
| executeQuery() | SELECT | ResultSet |
| executeUpdate() | INSERT, UPDATE, DELETE, CREATE, ALTER, DROP | int |
| execute() | Any Query | boolean |
| executeBatch() | Batch Queries | int[] |

---

# executeQuery()

Used only for **SELECT**.

```java
ResultSet rs =
stmt.executeQuery(query);
```

Returns

```
ResultSet
```

---

# executeUpdate()

Used for

- INSERT
- UPDATE
- DELETE
- CREATE
- ALTER
- DROP

```java
int rows =
stmt.executeUpdate(query);
```

Returns

```
Number of rows affected
```

---

# execute()

Used when query type is unknown.

Returns

```java
boolean
```

```
true
↓

ResultSet Returned

false
↓

Update Count Returned
```

---

# ResultSet

Stores rows returned by a SELECT query.

```java
ResultSet rs =
stmt.executeQuery(query);
```

---

# Cursor

Initial Position

```
Before First Row
```

Move Cursor

```java
rs.next();
```

Loop

```java
while(rs.next()){

}
```

---

# Reading Data

By Column Name

```java
rs.getInt("id");

rs.getString("name");
```

By Column Index

```java
rs.getInt(1);
```

Prefer **Column Name**.

---

# Common Getter Methods

| Method | SQL Type |
|----------|----------|
| getInt() | INT |
| getString() | VARCHAR |
| getDouble() | DOUBLE |
| getBoolean() | BOOLEAN |
| getDate() | DATE |

---

# Batch Processing

Purpose

Execute multiple SQL statements together.

Methods

```java
addBatch()

executeBatch()

clearBatch()
```

Returns

```java
int[]
```

Advantages

- Faster
- Fewer Network Calls
- Better Performance

---

# Internal Workflow

```
Application

↓

PreparedStatement

↓

Set Parameters

↓

Execute Query

↓

Database

↓

ResultSet

↓

Read Data

↓

Close Resources
```

---

# Best Practices

✅ Prefer PreparedStatement

✅ Use Try-With-Resources

✅ Avoid Hardcoding Credentials

✅ Close Resources

✅ Use Parameterized Queries

✅ Handle SQLException Properly

✅ Reuse PreparedStatement

---

# Resource Closing Order

```
ResultSet

↓

PreparedStatement

↓

Connection
```

---

# Try-With-Resources

```java
try(
Connection con = ...
PreparedStatement pstmt = ...
ResultSet rs = ...
){

}
```

Resources are automatically closed.

---

# Frequently Asked Interview Questions

### What is JDBC?

API for connecting Java with relational databases.

---

### Difference between Statement and PreparedStatement?

PreparedStatement is parameterized, faster, safer, and prevents SQL Injection.

---

### Why is PreparedStatement faster?

Because SQL is parsed and compiled once, then reused with different parameter values.

---

### Why does PreparedStatement prevent SQL Injection?

Because SQL and user input are sent separately to the database.

---

### Difference between executeQuery() and executeUpdate()?

| executeQuery() | executeUpdate() |
|----------------|-----------------|
| SELECT | INSERT, UPDATE, DELETE |
| Returns ResultSet | Returns int |

---

### What is ResultSet?

Stores rows returned by a SELECT query.

---

### Why do we use `next()`?

Moves the cursor to the next row.

---

### Where is the cursor initially?

Before the first row.

---

### Why use Batch Processing?

To reduce network calls and improve performance.

---

### Which interface is used most in real projects?

**PreparedStatement**

---

# One-Minute Revision

✔ JDBC connects Java to relational databases.

✔ DriverManager creates database connections.

✔ Connection represents an active database connection.

✔ Statement executes static SQL.

✔ PreparedStatement executes parameterized SQL.

✔ ResultSet stores SELECT query results.

✔ executeQuery() → ResultSet.

✔ executeUpdate() → int.

✔ execute() → boolean.

✔ Batch Processing improves performance.

✔ Always prefer PreparedStatement.

✔ Always use Try-With-Resources.

✔ Close resources properly.