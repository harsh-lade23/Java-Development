# Introduction

Java code execution

![Java code execution flow](code_execution_flow.png)


#### Why Maven is used

When we are using external libraries in our application then we need to search for the jar files of those application and need to install them manually, then manually implement it in ide. But, Maven can be used to automate this thing.

• Maven is a free and open-source build automation tool developed by the Apache Software Foundation.  
•It is primarily used to automate the build process of Java projects, including tasks such as compiling code, managing dependencies, packaging, testing, and deployment.


#### What Maven can Do?
Create the standard project folder structure.   
Download and manage required dependencies/libraries automatically.   
Execute unit test cases using testing frameworks like JUnit.   
Compile the project's source code.   
Package the project into deployable formats such as JAR or WAR

## Creating Maven Project
Use this command to create a maven project.

`mvn archetype:generate -DgroupId=com.nuvi -DartifactId=nuvi-app -DarchetypeArtifactId=maven-archetype-quickstart -DarchetypeVersion=1.4 -DinteractiveMode=false`
- Everything starting with `-` (hyphen) shows a parameter.

##### It creates a `pom` file:
A POM (Project Object Model) file is the core XML configuration file (pom.xml) used by the Apache Maven build automation tool to manage Java-based applications.



#### Terminologies
###### 1. Archetype:
Archetype is a template that defines the structure of a Maven project.   
**Examples:**  
maven-archetype-quickstart -> Java stand-alone application   
maven-archetype-webapp -> Java web application

###### 2. Group ID
Represents the organization or company name.   
Examples:
com.tcs, com.ibm, com.telusko   
**Note**: Group ID follows reverse domain name convention.


###### 3. Artifact ID
Represents the name of the project/module.   
Examples: telusko-app, amazon-app, flipkart-app


###### 4. Version
Specifies the version of the project.    
Examples: 0.0.1-SNAPSHOT, 1.0-RELEASE   
**SNAPSHOT** - Under development   
**RELEASE** - Final version, delivered to the client


###### 5. Packaging Type
Defines the packaging format of the project.   
Examples: jar, war.1.

Note : The default packaging is jar if not specified.

###### 6. Maven Dependencies
Libraries or external modules required for project development.    
Examples:  spring, hibernate, junit, kafka, redis



###### 7. Maven Repositories
Storage locations for Maven dependencies (artifacts/libraries).   
Examples:
Central Repository, 
Remote Repository,
Local Repository



## After Creating Maven Project
#### 1. Add Java plugin
```XML
  <properties>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    <maven.compiler.release>22</maven.compiler.release>
  </properties>
```

#### 2. Compile
Go inside the project
`mvn compile`   
Will create a target folder containing the byte code of the application.

**Note:** To remove the target folder, run - `mvn clean`

#### 3. Compile and test
Use `mvn test`, compiles and test the app.

#### 4. Creating Jar and War file (Packaging)
`mvn package`, create jar and war file

#### 5. Clean and Repackage
`mvn clean package`, removes existing target and re package the app.



## What are maven dependencies
![Dependencies](img_2_dependency.png)

## How maven works
![Working](img_3_working_maven.png)


## How to test your application?
1. First, we need to add plugin in our pom file for junit or other testing libs.
2. Make a test class in `test` directory.
3. Create methods in test class annotating with `@Test`, it will act like your test case.
4. Inside you test method, create instance of the class that you want to test method of.
5. Compare the expected value and actual result, and use equalAssert or relevant function to get your test case checked.
6. Run `mvn clean test` to clean and test the testcases.

Test Cases:
![testcase](img_4_testcase_code.png)

Pom:   
![pom](img_5_pom.png)

Result: 
![testcase result](img_6_testcases_result.png)
