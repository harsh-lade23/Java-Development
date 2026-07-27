# JDBC Part 2.3 - Statement vs PreparedStatement

Until now, we have been executing SQL queries using the `Statement` interface.

Although `Statement` is simple to use, it has several limitations regarding **security**, **performance**, and **maintainability**.

To overcome these limitations, JDBC provides another interface called **PreparedStatement**.

In real-world Java applications, **PreparedStatement is almost always preferred over Statement.**

---

# Statement

## What is Statement?

`Statement` is an interface provided by JDBC that allows a Java application to execute **static SQL queries**.

The SQL query is written as a normal String and sent to the database for execution.

```java
Statement statement = connection.createStatement();
```

Example

```java
String query =
        "SELECT * FROM studentInfo";

ResultSet rs = statement.executeQuery(query);
```

---

# Why do we need Statement?

Once a database connection is established, Java needs an object capable of sending SQL statements to the database.

That object is `Statement`.

Without it, we cannot execute SQL commands.

---

# Internal Working

```
Java Application
        │
        ▼
Statement Object
        │
        ▼
SQL String
        │
        ▼
Database Server
        │
Parses SQL
        │
Compiles SQL
        │
Executes SQL
        │
Returns Result
```

Notice that **every time** we execute a query, the database has to:

1. Parse the SQL.
2. Check its syntax.
3. Compile an execution plan.
4. Execute it.

This happens **every time**, even if only one value changes.

---

# Example

```java
Statement statement = connection.createStatement();

String query =
        "SELECT * FROM studentInfo WHERE id = 1";

ResultSet rs = statement.executeQuery(query);
```

---

# Problems with Statement

Although `Statement` works, it has several disadvantages.

---

## 1. SQL Injection

The biggest problem with `Statement` is that it is vulnerable to **SQL Injection**.

Suppose we write:

```java
String username = scanner.nextLine();

String query =
        "SELECT * FROM users WHERE username = '" +
        username + "'";
```

If the user enters

```
Rahul
```

The query becomes

```sql
SELECT * FROM users
WHERE username='Rahul'
```

Perfectly fine.

---

But suppose someone enters

```sql
' OR '1'='1
```

Now the generated query becomes

```sql
SELECT *
FROM users
WHERE username=''
OR '1'='1'
```

Since

```sql
'1'='1'
```

is always true,

the database returns **every row**.

This is called **SQL Injection**.

Attackers can sometimes:

- Read confidential data
- Modify data
- Delete records
- Bypass login systems

This is one of the biggest reasons why `Statement` is discouraged for queries containing user input.

---

## 2. Poor Performance

Suppose we execute

```java
SELECT * FROM studentInfo WHERE id = 1;
```

then

```java
SELECT * FROM studentInfo WHERE id = 2;
```

then

```java
SELECT * FROM studentInfo WHERE id = 3;
```

The database treats each query as a completely new SQL statement.

Each execution requires:

```
Parse

↓

Compile

↓

Execute
```

Even though only the value of `id` changes.

This unnecessary parsing and compilation make repeated execution slower.

---

## 3. Difficult to Maintain

Suppose a query contains many values.

```java
String query =
"INSERT INTO Student VALUES("
+ id + ", '"
+ name + "', '"
+ city + "', "
+ age + ")";
```

Such code quickly becomes:

- Hard to read
- Hard to debug
- Hard to maintain

---

# PreparedStatement

## What is PreparedStatement?

`PreparedStatement` is a child interface of `Statement`.

It is used to execute **parameterized SQL queries**.

Instead of writing values directly inside the SQL query, we place **placeholders (`?`)** and supply the values separately.

This makes the code:

- Faster
- Safer
- Easier to maintain

---

# Why do we need PreparedStatement?

PreparedStatement solves almost every major limitation of Statement.

It

- Prevents SQL Injection.
- Improves performance for repeated queries.
- Makes the code cleaner.
- Separates SQL from data.

---

# Creating a PreparedStatement

Instead of

```java
Statement statement =
        connection.createStatement();
```

we write

```java
String query =
        "SELECT * FROM studentInfo WHERE id = ?";

PreparedStatement pstmt =
        connection.prepareStatement(query);
```

Notice the `?`.

This is called a **parameter placeholder**.

---

# What are Parameterized Queries?

A parameterized query is an SQL statement containing one or more placeholders (`?`).

Example

```sql
SELECT *
FROM studentInfo
WHERE id = ?
```

Later,

```java
pstmt.setInt(1, 5);
```

replaces

```
?
```

with

```
5
```

before execution.

---

# Setting Parameters

PreparedStatement provides various setter methods.

| Method | SQL Type |
|----------|----------|
| setInt() | INT |
| setString() | VARCHAR |
| setDouble() | DOUBLE |
| setBoolean() | BOOLEAN |
| setDate() | DATE |

Example

```java
String query =
        "SELECT * FROM studentInfo WHERE id=?";

PreparedStatement pstmt =
        connection.prepareStatement(query);

pstmt.setInt(1, 2);

ResultSet rs =
        pstmt.executeQuery();
```

Notice that we no longer pass the SQL query to `executeQuery()`.

The query was already supplied while creating the `PreparedStatement`.

---

# Internal Working

```
Java Application
        │
        ▼
PreparedStatement
        │
        ▼
SQL with ?
        │
        ▼
Database

First Time

Parse

↓

Compile

↓

Store Execution Plan

↓

Execute

Next Time

Set New Values

↓

Reuse Existing Plan

↓

Execute
```

Unlike `Statement`, the SQL statement is compiled once and reused multiple times.

---

# Why is PreparedStatement Faster?

Imagine searching students by ID.

With Statement

```
SELECT * WHERE id=1

↓

Parse

↓

Compile

↓

Execute

-----------------

SELECT * WHERE id=2

↓

Parse

↓

Compile

↓

Execute

-----------------

SELECT * WHERE id=3

↓

Parse

↓

Compile

↓

Execute
```

Compilation happens every time.

---

With PreparedStatement

```
SELECT * WHERE id=?

↓

Parse Once

↓

Compile Once

↓

Execution Plan Stored

↓

id=1

Execute

↓

id=2

Execute

↓

id=3

Execute
```

Only parameter values change.

The database reuses the compiled execution plan.

---

# Why does PreparedStatement Prevent SQL Injection?

This is one of the most important interview questions.

When using PreparedStatement,

SQL and user data are sent **separately** to the database.

Example

```java
String query =
        "SELECT * FROM users WHERE username=?";

PreparedStatement pstmt =
        connection.prepareStatement(query);

pstmt.setString(1, username);
```

Suppose the user enters

```sql
' OR '1'='1
```

PreparedStatement does **not** treat this as SQL.

Instead, it treats it as plain text.

So the query remains

```sql
SELECT *
FROM users
WHERE username = ?
```

and the entered value becomes just another String.

The malicious SQL is **never executed**.

---

# Common Mistakes

## Wrong

```java
PreparedStatement pstmt =
connection.prepareStatement(query);

pstmt.executeQuery(query);
```

Wrong.

The SQL query has already been provided.

Correct

```java
pstmt.executeQuery();
```

---

## Wrong

```java
pstmt.setInt(0, 5);
```

Parameter indexing starts from **1**, not **0**.

Correct

```java
pstmt.setInt(1, 5);
```

---

# Statement vs PreparedStatement

> **Insert your comparison image here.**  
> *The image provides a quick visual comparison. The table below explains each point in detail.*

| Feature | Statement | PreparedStatement |
|---------|-----------|-------------------|
| Query Type | Static | Parameterized |
| Compilation | Every execution | Once |
| Performance | Slower for repeated queries | Faster |
| SQL Injection | Vulnerable | Prevents SQL Injection |
| Readability | Lower | Higher |
| User Input | String Concatenation | Placeholders (`?`) |
| Recommended | Rarely | Yes, in almost all applications |

---

# Which One Should We Use?

For almost every real-world application,

✅ Use **PreparedStatement**.

Use `Statement` only for:

- Simple static SQL
- Learning JDBC
- Database administration tools
- Cases where parameters are genuinely unnecessary

---

# Best Practices

✔ Prefer PreparedStatement over Statement.

✔ Never concatenate user input directly into SQL queries.

✔ Use meaningful variable names such as `preparedStatement` or `pstmt`.

✔ Match the correct `setXXX()` method with the SQL data type.

✔ Reuse the same PreparedStatement whenever executing the same query multiple times with different values.

---

# Interview Questions

### What is PreparedStatement?

### Why is PreparedStatement preferred over Statement?

### What are parameterized queries?

### Why does PreparedStatement prevent SQL Injection?

### Why is PreparedStatement faster?

### Why do parameter indexes start from 1?

### Is PreparedStatement a class or an interface?

### Does PreparedStatement extend Statement?

### When would you still use Statement?

### Can PreparedStatement execute INSERT, UPDATE and DELETE?

Answer:

Yes.

It can execute every SQL operation using:

- executeQuery()
- executeUpdate()
- execute()