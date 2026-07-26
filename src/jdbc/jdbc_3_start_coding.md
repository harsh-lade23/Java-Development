# JDBC - Connecting Java with MySQL

JDBC (Java Database Connectivity) is a standard Java API that allows Java applications to communicate with relational databases like MySQL, PostgreSQL, Oracle, SQL Server, etc.

One of the biggest advantages of JDBC is that our Java code remains almost the same for every RDBMS. Usually, only the JDBC Driver, JDBC URL, username, and password change.

---

# JDBC Workflow

1. Prepare the database.
2. Load and Register the JDBC Driver.
3. Establish a connection.
4. Create a Statement.
5. Execute SQL queries.
6. Process the ResultSet.
7. Close all resources.

```
Java Application
        │
        ▼
 DriverManager
        │
        ▼
 JDBC Driver
        │
        ▼
 Database Server
```

---

# Step 1: Prepare the Database

Before Java can communicate with a database, the database and required tables must already exist.

Since I am using MySQL, I created a database named `jdbclearning` using MySQL Workbench.

![img_2.png](img_4_sql_workbench.png)

---

# Step 2: Load and Register the JDBC Driver

The JDBC Driver acts as a bridge between Java and the database.

It understands:
- JDBC API calls from Java
- Database-specific protocol used by MySQL

Without a JDBC Driver, Java cannot communicate with the database.

```java
public static void main(String[] args) throws ClassNotFoundException {

    Class.forName("com.mysql.cj.jdbc.Driver");

}
```

## What is `Class.forName()`?

`Class.forName()` loads and initializes the specified class into the JVM.

When the MySQL Driver class is initialized, its static block automatically registers the driver with `DriverManager`.

After registration, `DriverManager` knows which driver should be used whenever we request a database connection.

### Internal Working

```
Class.forName("com.mysql.cj.jdbc.Driver")
                │
                ▼
Driver Class Loaded
                │
                ▼
Static Block Executes
                │
                ▼
Driver Registers Itself
                │
                ▼
DriverManager Stores Driver
```

---

## Why do we register the driver?

A single Java application can work with multiple databases.

For example,

- MySQL
- PostgreSQL
- Oracle
- SQL Server

`DriverManager` keeps track of all registered JDBC drivers.

When we request a connection, it checks which registered driver understands the given JDBC URL and uses that driver to establish the connection.

---

## Modern Java Note

Since JDBC 4.0 (Java 6), manually calling `Class.forName()` is usually **not required**.

Most modern JDBC drivers automatically register themselves using Java's **Service Provider Interface (SPI)**.

However, many tutorials still use `Class.forName()` because:

- It works with older JDBC versions.
- It makes the registration process easy to understand.
- It explicitly shows what is happening internally.

---

## Another Way to Register the Driver

```java
DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
```

This method manually registers the JDBC Driver with `DriverManager`.

Unlike `Class.forName()`, here we explicitly create the driver object and register it ourselves.

---

# Step 3: Establish the Connection

After registering the driver, we establish a connection with the database.

`DriverManager` provides the `getConnection()` method.

```java
String url = "jdbc:mysql://localhost:3306/jdbclearning";
String user = "root";
String pass = "hars1h";

Connection connection =
        DriverManager.getConnection(url, user, pass);
```

The method returns a `Connection` object representing the active connection between our Java application and the database.

---

## Internal Working

```
Application
      │
      ▼
DriverManager
      │
Finds Matching Driver
      ▼
MySQL Driver
      │
Creates Network Connection
      ▼
MySQL Database
```

---

## Understanding the JDBC URL

```
jdbc:mysql://localhost:3306/jdbclearning
```

Breakdown:

| Part | Meaning |
|------|---------|
| jdbc | JDBC protocol |
| mysql | Database type |
| localhost | Database server |
| 3306 | MySQL default port |
| jdbclearning | Database name |

---

# Step 4: Create a Statement

After establishing the connection, we need a `Statement` object to execute SQL queries.

```java
Statement statement = connection.createStatement();
```

---

## What is a Statement?

A `Statement` is an object used to send SQL queries from a Java application to the database.

Without a Statement, we cannot execute SQL commands.

---

## Internal Working

```
Connection
      │
createStatement()
      │
Statement
      │
executeQuery()
      │
Database
```

---

## Types of Statements

### 1. Statement

- Executes simple SQL queries.
- SQL is compiled every time.
- Not safe against SQL Injection.

Example:

```java
Statement statement = connection.createStatement();
```

---

### 2. PreparedStatement

- Preferred in real projects.
- SQL is precompiled.
- Faster for repeated execution.
- Prevents SQL Injection.

---

### 3. CallableStatement

Used to execute Stored Procedures.

---

# Step 5: Execute SQL Queries

Using the Statement object, we can execute SQL queries.

Some commonly used methods are:

| Method | Used For |
|---------|----------|
| executeQuery() | SELECT queries |
| executeUpdate() | INSERT, UPDATE, DELETE |
| execute() | Any SQL query |
| executeBatch() | Multiple queries together |

(We'll study these methods in detail later.)

---

# Step 6: Process the Result

When executing a `SELECT` query, JDBC returns the result as a `ResultSet`.

A `ResultSet` contains rows returned by the database.

```
Database
      │
      ▼
ResultSet
      │
Cursor
      │
next()
      │
Read Data
```

(We'll learn ResultSet in detail later.)

---

# Step 7: Close All Resources

Always close JDBC resources after completing database operations.

```java
statement.close();
connection.close();
```

Resources should generally be closed in reverse order of their creation.

```
ResultSet
     │
     ▼
Statement
     │
     ▼
Connection
```

Closing resources prevents memory leaks and releases database resources.

---

## Modern Way (Recommended)

Instead of manually closing resources, Java provides **Try-With-Resources**.

```java
try (
    Connection connection =
        DriverManager.getConnection(url, user, pass);

    Statement statement =
        connection.createStatement()
) {

    // Database operations

}
```

Resources implementing `AutoCloseable` are automatically closed after the `try` block.

---

# Does the Workflow Change for Different Databases?

No.

The overall JDBC workflow remains exactly the same for all relational databases.

Only these things usually change:

- JDBC Driver
- JDBC URL
- Username
- Password

Everything else remains the same because JDBC provides a common API for all relational databases.

| Database | Driver Class | JDBC URL |
|----------|--------------|----------|
| MySQL | com.mysql.cj.jdbc.Driver | jdbc:mysql://... |
| PostgreSQL | org.postgresql.Driver | jdbc:postgresql://... |
| Oracle | oracle.jdbc.OracleDriver | jdbc:oracle:thin:@... |
| SQL Server | com.microsoft.sqlserver.jdbc.SQLServerDriver | jdbc:sqlserver://... |

---

# Interview Questions

1. What is JDBC?
2. Why do we need JDBC?
3. What is the role of the JDBC Driver?
4. What is DriverManager?
5. What is `Class.forName()`?
6. Is `Class.forName()` still required today?
7. What is the difference between `Class.forName()` and `DriverManager.registerDriver()`?
8. What is a Connection object?
9. Explain the JDBC URL.
10. What is a Statement?
11. What are the types of Statements?
12. Why is PreparedStatement preferred over Statement?
13. What is ResultSet?
14. Why should JDBC resources be closed?
15. What is Try-With-Resources?
16. Does the JDBC workflow change for different databases?
