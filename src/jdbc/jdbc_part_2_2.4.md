# JDBC Part 2.4 - Batch Processing & Best Practices

Until now, we've learned how to execute one SQL query at a time.

But imagine we need to insert **10,000 students** into the database.

Should we execute 10,000 individual queries?

No.

That would be extremely slow because every query requires communication between the Java application and the database server.

To solve this problem, JDBC provides **Batch Processing**.

---

# Batch Processing

## What is Batch Processing?

Batch Processing is the process of grouping multiple SQL statements together and sending them to the database in a single request.

Instead of:

```
Application
     │
     ▼
Insert Row 1

↓

Database

↓

Insert Row 2

↓

Database

↓

Insert Row 3

↓

Database
```

we send

```
Application

↓

Batch

↓

Database

↓

Insert All Rows Together
```

This greatly reduces communication between Java and the database, making execution much faster.

---

# Why do we need Batch Processing?

Suppose we need to insert 1000 records.

Without Batch Processing

```
Insert 1

↓

Network Call

↓

Insert 2

↓

Network Call

↓

Insert 3

↓

Network Call

...

1000 Network Calls
```

With Batch Processing

```
Prepare 1000 Queries

↓

Send Together

↓

1 Network Call
```

Less communication means better performance.

---

# Methods Used in Batch Processing

PreparedStatement provides three important methods.

| Method | Purpose |
|---------|----------|
| addBatch() | Adds current query to the batch |
| executeBatch() | Executes all queries together |
| clearBatch() | Removes all queries from the batch |

---

# addBatch()

`addBatch()` does **not** execute the SQL statement.

It simply stores it inside the batch.

Example

```java
PreparedStatement pstmt =
connection.prepareStatement(
"INSERT INTO Student VALUES(?, ?, ?)"
);

pstmt.setInt(1,1);
pstmt.setString(2,"Rahul");
pstmt.setInt(3,20);

pstmt.addBatch();
```

Nothing has been inserted into the database yet.

---

# executeBatch()

This method executes every SQL statement that has been added using `addBatch()`.

```java
int[] result =
pstmt.executeBatch();
```

---

# Return Type

```java
int[]
```

Each element of the array represents the number of rows affected by each SQL statement.

Example

```
[1,1,1,1]
```

means

```
Query 1

↓

1 Row Affected

Query 2

↓

1 Row Affected

Query 3

↓

1 Row Affected

...
```

---

# Example

```java
String query =
"INSERT INTO Student VALUES(?,?,?)";

PreparedStatement pstmt =
connection.prepareStatement(query);

pstmt.setInt(1,1);
pstmt.setString(2,"Rahul");
pstmt.setInt(3,20);

pstmt.addBatch();

pstmt.setInt(1,2);
pstmt.setString(2,"Aman");
pstmt.setInt(3,21);

pstmt.addBatch();

pstmt.setInt(1,3);
pstmt.setString(2,"Mohit");
pstmt.setInt(3,22);

pstmt.addBatch();

pstmt.executeBatch();
```

Notice that the SQL statement is prepared only once.

Only the parameter values change.

---

# clearBatch()

Suppose we accidentally added wrong queries to the batch.

Instead of executing them,

```java
pstmt.clearBatch();
```

removes every query currently stored in the batch.

---

# Internal Working

```
Application

↓

PreparedStatement

↓

setXXX()

↓

addBatch()

↓

setXXX()

↓

addBatch()

↓

setXXX()

↓

addBatch()

↓

executeBatch()

↓

Database
```

Only one communication with the database is required.

---

# When should we use Batch Processing?

Use Batch Processing when:

- Importing CSV files
- Importing Excel data
- Inserting thousands of records
- Bulk updates
- Bulk deletes

Avoid it for small numbers of records where readability is more important than performance.

---

# Best Practices

Now that we've learned the basic JDBC workflow, let's see how professional applications are written.

---

# 1. Always Prefer PreparedStatement

Instead of

```java
Statement stmt = connection.createStatement();
```

Prefer

```java
PreparedStatement pstmt =
connection.prepareStatement(query);
```

Why?

- Prevents SQL Injection.
- Better performance.
- Cleaner code.

---

# 2. Use Try-With-Resources

Instead of

```java
connection.close();
statement.close();
resultSet.close();
```

write

```java
try(
    Connection connection =
    DriverManager.getConnection(url,user,password);

    PreparedStatement pstmt =
    connection.prepareStatement(query);

    ResultSet rs =
    pstmt.executeQuery();
){

}
```

Java automatically closes every resource.

This is the recommended approach since Java 7.

---

# 3. Never Hardcode Database Credentials

Avoid

```java
String user="root";
String password="root123";
```

Instead,

store configuration inside a

```
properties
```

or

```
yaml
```

file.

Examples include:

- db.properties
- application.properties
- application.yml

This improves security and makes configuration easier to manage.

---

# 4. Handle Exceptions Properly

During learning,

writing

```java
throws SQLException
```

is perfectly fine because it keeps the examples simple.

However, in real applications, you should handle exceptions using a `try-catch` block.

Example

```java
try{

    // Database code

}
catch(SQLException e){

    e.printStackTrace();

}
```

In production applications, exceptions are usually logged instead of simply printing the stack trace.

---

# 5. Create a Utility Class

Instead of writing

```java
Class.forName(...);

DriverManager.getConnection(...);
```

inside every class,

create a utility class.

Example

```
DBUtil

↓

getConnection()

↓

closeConnection()
```

Every class can then reuse the same methods.

Benefits

- Less duplicate code
- Easier maintenance
- Better organization

We'll implement this utility class later when we build larger projects.

---

# 6. Close Resources in Reverse Order

Resources depend on one another.

Always close them in reverse order.

```
ResultSet

↓

PreparedStatement

↓

Connection
```

Or simply use **Try-With-Resources**, which does this automatically.

---

# 7. Keep SQL Separate from Java Logic

Avoid writing very long SQL queries inside Java code whenever possible.

For large applications, organize SQL cleanly and avoid unnecessary string concatenation.

Readable code is easier to maintain.

---

# Complete JDBC Workflow

```
Load Driver

↓

Create Connection

↓

Create PreparedStatement

↓

Set Parameters

↓

Execute Query

↓

Process ResultSet

↓

Close Resources
```

---

# Real Project Workflow

```
Controller

↓

Service

↓

Repository (DAO)

↓

DBUtil

↓

Database
```

As you move to Spring Boot, you'll notice that frameworks automate much of this process, but they are still built on the same JDBC concepts you've learned here.

---

# Interview Questions

### What is Batch Processing?

### Why is Batch Processing faster?

### What is the difference between addBatch() and executeBatch()?

### What does executeBatch() return?

### Why should we use Try-With-Resources?

### Why shouldn't database credentials be hardcoded?

### Why is DBUtil created?

### Why should PreparedStatement be preferred over Statement?

### How does Batch Processing reduce execution time?

### Which JDBC feature is used most in real projects?

Answer:

PreparedStatement.

---

# JDBC Revision Summary

✅ JDBC provides a standard API to communicate with relational databases.

✅ DriverManager establishes database connections.

✅ Connection represents an active database connection.

✅ Statement executes static SQL.

✅ PreparedStatement executes parameterized SQL and is preferred in real projects.

✅ ResultSet stores rows returned by SELECT queries.

✅ executeQuery() returns a ResultSet.

✅ executeUpdate() returns the number of affected rows.

✅ execute() can execute any SQL statement.

✅ Batch Processing groups multiple SQL statements together to improve performance.

✅ Try-With-Resources automatically closes JDBC resources.

✅ Use PreparedStatement and proper exception handling when building real applications.