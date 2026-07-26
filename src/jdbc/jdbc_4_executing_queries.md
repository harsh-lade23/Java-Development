# Executing RDBMS Queries and Processing Result Using JDBC


## 1. Non-select Queries
For non-select queries. We have to use `executeUpdate()` function.
The return type of it, is integer, that represents the number of rows affected.

```java
        //Writing the query
        String query = "insert into studentInfo(id, name, sname, sage) values(2, 'Mohit', 'Yadav', 26 )";
        int result =statement.executeUpdate(query);
        //Process the result

        if(result==0) System.out.println("Unable to run the query");
        else System.out.println("Successfully executed the query and "+result+" rows affected.");
        
```