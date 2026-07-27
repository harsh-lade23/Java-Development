# JDBC Part 2.2 - Processing Query Results using ResultSet

In the previous section, we learned how to execute SQL queries using methods like `executeQuery()` and `executeUpdate()`.

For `SELECT` queries, `executeQuery()` returns a **ResultSet** object.

The next step is to process the data stored inside that `ResultSet`.

---

# What is ResultSet?

`ResultSet` is an interface in JDBC that represents the data returned by a `SELECT` query.

Think of it as a table stored in memory, where each row corresponds to a record returned by the database.

```java
String query = "SELECT * FROM studentInfo";

ResultSet resultSet = statement.executeQuery(query);
```

Here,

- The query is executed.
- The database sends back the matching rows.
- JDBC stores those rows inside a `ResultSet` object.

---

# Why do we need ResultSet?

Suppose our database contains:

| id | name | age |
|----|------|-----|
| 1 | Rahul | 20 |
| 2 | Mohit | 22 |
| 3 | Aman | 19 |

When we execute

```sql
SELECT * FROM studentInfo;
```

multiple rows are returned.

Java needs an object to hold these rows and allow us to read them one by one.

That object is called **ResultSet**.

---

# Internal Working

```
Database
        │
        ▼
Executes SELECT Query
        │
        ▼
Rows Returned
        │
        ▼
JDBC Driver
        │
        ▼
ResultSet Object
        │
        ▼
Java Application Reads Data
```

---

# The Cursor

The most important concept in `ResultSet` is the **Cursor**.

A cursor is a pointer that indicates the current row being accessed.

When a `ResultSet` is first created, the cursor is **not on the first row**.

Instead, it is positioned **before the first row**.

```
          Cursor
             │
             ▼

Before First Row
------------------------
1 Rahul 20
2 Mohit 22
3 Aman 19
------------------------
After Last Row
```

This is why we cannot directly read data immediately after calling `executeQuery()`.

For example,

```java
ResultSet rs = statement.executeQuery(query);

System.out.println(rs.getString("name"));
```

This throws an exception because the cursor has not moved to any row yet.

---

# Moving the Cursor

To move the cursor to the next row, JDBC provides the `next()` method.

```java
rs.next();
```

After calling `next()` once,

```
Before First Row

------------------------
▶ 1 Rahul 20
2 Mohit 22
3 Aman 19
------------------------
```

Calling it again moves the cursor to the second row.

```
Before First Row

------------------------
1 Rahul 20
▶ 2 Mohit 22
3 Aman 19
------------------------
```

Eventually,

```
Before First Row

------------------------
1 Rahul 20
2 Mohit 22
3 Aman 19
------------------------
        ▲
        Cursor
After Last Row
```

At this point,

```java
rs.next()
```

returns

```java
false
```

because there are no more rows.

---

# Return Type of next()

```java
boolean
```

| Return Value | Meaning |
|--------------|---------|
| true | Cursor successfully moved to the next row |
| false | No more rows are available |

---

# Reading Data

Once the cursor points to a valid row, we can read column values.

Example

```java
ResultSet rs = statement.executeQuery(query);

while(rs.next()){

    int id = rs.getInt("id");
    String name = rs.getString("name");
    int age = rs.getInt("sage");

    System.out.println(id + " " + name + " " + age);

}
```

Output

```
1 Rahul 20
2 Mohit 22
3 Aman 19
```

---

# Why do we use while(rs.next())?

Because we usually don't know how many rows the query will return.

`next()` keeps moving the cursor until there are no more rows.

```
next()

↓

Read Row 1

↓

next()

↓

Read Row 2

↓

next()

↓

Read Row 3

↓

next()

↓

false

↓

Loop Ends
```

This is why almost every JDBC program processes records using

```java
while(rs.next())
```

---

# Reading Data by Column Name

```java
String name = rs.getString("name");
```

Advantages

- Easy to read
- Independent of column order
- Recommended in most cases

---

# Reading Data by Column Index

```java
String name = rs.getString(2);
```

Here,

```
SELECT id, name, age
```

means

```
1 → id
2 → name
3 → age
```

Although this is slightly faster, it is generally avoided because changing the order of columns in the query can break the code.

**Best Practice:** Prefer reading columns by **column name** unless you have a specific reason to use indexes.

---

# Common getXXX() Methods

JDBC provides different getter methods based on the SQL data type.

| Method | SQL Type |
|---------|----------|
| getInt() | INT |
| getLong() | BIGINT |
| getDouble() | DOUBLE |
| getFloat() | FLOAT |
| getBoolean() | BOOLEAN |
| getString() | VARCHAR, CHAR, TEXT |
| getDate() | DATE |
| getTime() | TIME |
| getTimestamp() | TIMESTAMP |

Example

```java
int id = rs.getInt("id");
String name = rs.getString("name");
Date dob = rs.getDate("dob");
```

Always choose the getter that matches the column's data type.

---

# Common Mistakes

## ❌ Reading before calling next()

```java
ResultSet rs = statement.executeQuery(query);

System.out.println(rs.getString("name"));
```

Wrong.

The cursor is still before the first row.

Correct

```java
rs.next();

System.out.println(rs.getString("name"));
```

---

## ❌ Assuming only one row exists

Wrong

```java
rs.next();

System.out.println(rs.getString("name"));
```

This only reads the first row.

Correct

```java
while(rs.next()){

    System.out.println(rs.getString("name"));

}
```

---

## ❌ Using the wrong getter

Wrong

```java
String age = rs.getString("sage");
```

when `sage` is an integer and you intend to work with it numerically.

Better

```java
int age = rs.getInt("sage");
```

Use the getter that best matches the SQL column type.

---

# Best Practices

✔ Always process `ResultSet` inside a `while(rs.next())` loop unless you know the query returns exactly one row.

✔ Access columns by their names for better readability and maintainability.

✔ Close the `ResultSet` after use (or use try-with-resources, which we'll discuss later).

✔ Match the `getXXX()` method with the corresponding SQL data type.

---

# Interview Questions

### 1. What is ResultSet?

A `ResultSet` is a JDBC object that stores the rows returned by a `SELECT` query and allows Java programs to read them one row at a time.

---

### 2. Why do we call `next()` before reading data?

Because the cursor is initially positioned **before the first row**. Calling `next()` moves it to the first available row.

---

### 3. What does `next()` return?

It returns:

- `true` if another row exists.
- `false` if there are no more rows.

---

### 4. Can we use `executeUpdate()` to get a ResultSet?

No. `executeUpdate()` returns the number of rows affected. Only `executeQuery()` returns a `ResultSet`.

---

### 5. Which is better: column name or column index?

For most applications, using **column names** is preferred because it makes the code easier to read and less dependent on the order of columns in the query.

---

# Summary

- `executeQuery()` returns a `ResultSet`.
- A `ResultSet` stores rows returned by a `SELECT` query.
- The cursor starts **before the first row**.
- `next()` moves the cursor one row forward.
- `next()` returns `true` until there are no more rows.
- Use `while(rs.next())` to process multiple records.
- Prefer reading columns by name and use the appropriate `getXXX()` method for each SQL data type.