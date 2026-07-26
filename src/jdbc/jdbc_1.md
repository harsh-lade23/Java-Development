#  JDBC (Java Database Connectivity)

## Introduction


Whenever we are running any application, it's data is being stored in RAM (volatile memory) that gets vanished.
So, there are only two options to save it permanently:     
1. Hard disk (saved by IO file handling).
2. Database (connected via JDBC).

![intro](img/img_1_intro.png)


## How JDBC Works
There are different types of database that we may need to our application to connect with. Now, every database
has its own implementation and architecture, so we will need different line of codes to implement them in our project.
So, DB vendors wrote those code and provided them as JAR files, now we can install those JAR files, and use them in our project.
These JAR files provide us different interfaces that we need to implement, and use the database.

> JDBC Drivers class provides the implementation of connectors.


![steps](img/img_2_steps.png)
![steps](img/img_3_steps.png)