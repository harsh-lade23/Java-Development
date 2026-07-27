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

more...

## 2. Select queries.



# EXPLAIN OTHER QUERIES AS WELL.


A section for best practices at the end, like making a util class with functions to connect drivers, initialize and free resource, using proper try-catch blocks. Don't give them directly, first explain concepts (like writing query and all - throw exceptions) with basic raw and then tell them to follow, also tell why we are doing anything.


# Prepare Statement
why, what, how, diff, etc...
parametrized queries.
prepare stmt = compile once execute anytime. Need always a new statement object everytime wants to execute a new query.    
prepare statement is child of statement.   



How to process the results of these functions


# Batches 
