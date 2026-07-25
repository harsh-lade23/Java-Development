# Maven

## Introduction

**Maven** is a **build automation and dependency management tool** developed by the **Apache Software Foundation**. It is primarily used for Java projects to automate tasks like dependency management, compilation, testing, packaging, and deployment.

---

## Java Code Execution Flow

![Java code execution flow](notes/code_execution_flow.png)

> **Note:** Unit testing is an optional phase. Maven executes tests (if present) before packaging the application.

---

## Why Maven is Used

Before Maven, developers had to:

- Search and download JAR files manually.
- Add those JAR files to the project manually.
- Keep track of library versions.
- Compile and package the project manually.

Maven automates all of these tasks, making project development faster, easier, and more consistent across different machines.

### Maven can:

- Manage dependencies automatically.
- Compile source code.
- Execute unit tests.
- Package the project into JAR or WAR files.
- Standardize the project structure.
- Execute plugins for different build tasks.

---

## What Maven Can Do?

- Create the standard project folder structure.
- Download and manage required dependencies automatically.
- Compile Java source code.
- Execute unit test cases using frameworks like JUnit.
- Package the project into deployable formats such as **JAR** or **WAR**.
- Install the packaged application into the local Maven repository.
- Simplify the complete build lifecycle.

---

## Standard Maven Project Structure

```text
project/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   │
│   └── test/
│       ├── java/
│       └── resources/
│
├── target/
│
└── pom.xml
```

### Folder Description

| Folder/File | Purpose |
|-------------|---------|
| `src/main/java` | Production source code |
| `src/main/resources` | Configuration files, properties, etc. |
| `src/test/java` | Unit test classes |
| `src/test/resources` | Test resources |
| `target` | Generated build files (.class, JAR, WAR, etc.) |
| `pom.xml` | Maven configuration file |

---

# Creating a Maven Project

Use the following command:

```bash
mvn archetype:generate \
-DgroupId=com.nuvi \
-DartifactId=nuvi-app \
-DarchetypeArtifactId=maven-archetype-quickstart \
-DarchetypeVersion=1.4 \
-DinteractiveMode=false
```

> Everything starting with `-` (hyphen) represents a Maven parameter.

### After running this command Maven automatically:

- Creates the standard project structure.
- Generates a `pom.xml` file.
- Creates sample source and test classes.
- Downloads the required Maven plugins.

---

## POM (Project Object Model)

The **POM (Project Object Model)** is the core XML configuration file (`pom.xml`) of every Maven project.

It contains:

- Project information
- Dependencies
- Plugins
- Java version
- Packaging type
- Build configuration

---

# Important Terminologies

## 1. Archetype

An **Archetype** is a project template used by Maven to generate a project with a predefined structure.

**Examples**

- `maven-archetype-quickstart` → Java console application
- `maven-archetype-webapp` → Java web application

---

## 2. Group ID

Represents the organization, company, or domain.

Examples:

- `com.tcs`
- `com.ibm`
- `com.nuvi`

> **Note:** It usually follows the **reverse domain name convention**.

---

## 3. Artifact ID

Represents the name of the project or module.

Examples:

- `amazon-app`
- `flipkart-app`
- `nuvi-app`

---

## 4. Version

Represents the current version of the project.

Examples:

```
1.0.0
1.0.1
2.0.0
1.0.0-SNAPSHOT
```

### SNAPSHOT

A development version that is still changing.

### Stable Version

A released version intended for production use.

> **Interview Tip:** Nowadays, `1.0.0-SNAPSHOT` is much more common than `1.0-RELEASE`.

---

## 5. Packaging Type

Defines how the application will be packaged.

Examples:

### JAR

Used for standalone Java applications.

### WAR

Used for Java Web Applications deployed on servers like **Apache Tomcat**.

> **Note:** The default packaging type is **JAR** if not specified.

---

## 6. Maven Dependencies

Dependencies are external libraries required by the project.

Examples:

- Spring Framework
- Hibernate
- JUnit
- Kafka
- Redis

Every dependency consists of:

- Group ID
- Artifact ID
- Version

Example:

```xml
<dependency>
    <groupId>org.springframework</groupId>
    <artifactId>spring-core</artifactId>
    <version>6.1.7</version>
</dependency>
```

---

## Dependency Scope (Interview Important)

| Scope | Purpose |
|--------|---------|
| `compile` | Default scope. Available everywhere. |
| `test` | Used only while testing. |
| `runtime` | Needed only while running the application. |
| `provided` | Expected to be provided by the server (e.g., Tomcat). |

---

## 7. Maven Repositories

Repositories are storage locations that contain Maven artifacts (libraries).

### Local Repository

Stored on your own computer.

Default location:

**Windows**

```text
C:\Users\<username>\.m2\repository
```

Contains all downloaded dependencies.

---

### Central Repository

The official online repository maintained by Maven.

If a dependency is not available locally, Maven downloads it from the Central Repository.

---

### Remote Repository

A private repository maintained by an organization.

Examples:

- Nexus
- Artifactory

Used mostly in companies.

---

# After Creating the Maven Project

## 1. Configure Java Version

```xml
<properties>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    <maven.compiler.release>22</maven.compiler.release>
</properties>
```

---

## 2. Compile

```bash
mvn compile
```

Compiles the source code and generates `.class` files inside:

```text
target/classes
```

**Flow**

```
.java
   ↓
Compiler
   ↓
.class
```

To remove the generated files:

```bash
mvn clean
```

---

## 3. Run Unit Tests

```bash
mvn test
```

Compiles and executes all test cases.

---

## 4. Package

```bash
mvn package
```

Packages the application into a **JAR** or **WAR** file inside the `target` directory.

---

## 5. Install

```bash
mvn install
```

Packages the application and installs it into the **Local Maven Repository (`.m2`)**.

> **Interview Tip**
>
> `package` creates the JAR/WAR.
>
> `install` creates the JAR/WAR **and** stores it in the local Maven repository.

---

## 6. Clean and Package

```bash
mvn clean package
```

Removes the old build files and creates a fresh package.

---

# Maven Build Lifecycle (Interview Important)

```
validate
      ↓
compile
      ↓
test
      ↓
package
      ↓
verify
      ↓
install
      ↓
deploy
```

> Running

```bash
mvn package
```

automatically executes

```
validate
↓
compile
↓
test
↓
package
```

---

# Maven Plugins

Plugins add extra functionality to Maven.

Common plugins:

| Plugin | Purpose |
|---------|---------|
| Maven Compiler Plugin | Compiles Java code |
| Maven Surefire Plugin | Runs JUnit tests |
| Spring Boot Maven Plugin | Builds and runs Spring Boot applications |

---

# What are Maven Dependencies?

![Dependencies](notes/img_2_dependency.png)

Dependencies are external libraries that provide additional functionality to your project.

Instead of downloading them manually, Maven automatically downloads and manages them using the `pom.xml` file.

---

# How Maven Works

![Working](notes/img_3_working_maven.png)

When Maven needs a dependency:

1. It first checks the **Local Repository (`.m2`)**.
2. If the dependency is available, Maven uses it.
3. Otherwise, Maven downloads it from the **Maven Central Repository**.
4. After downloading, Maven stores it in the Local Repository for future use.

---

# How to Test Your Application?

1. Add the required testing dependency (e.g., JUnit) to the `pom.xml`.
2. Create a test class inside `src/test/java`.
3. Create test methods using the `@Test` annotation.
4. Create an object of the class you want to test.
5. Compare the expected and actual values using assertion methods like:
    - `assertEquals()`
    - `assertTrue()`
    - `assertFalse()`
6. Run:

```bash
mvn clean test
```

to execute all test cases.

---

## Test Cases

![testcase](notes/img_4_testcase_code.png)

---

## POM

![pom](notes/img_5_pom.png)

---

## Result

![testcase result](notes/img_6_testcases_result.png)

---

# Frequently Asked Interview Questions

1. What is Maven?
2. Why do we use Maven?
3. What is `pom.xml`?
4. What is the difference between JAR and WAR?
5. What is the difference between `mvn package` and `mvn install`?
6. What are Maven repositories?
7. What is a dependency in Maven?
8. What is an Archetype?
9. What is the purpose of Group ID and Artifact ID?
10. What is a SNAPSHOT version?
11. Explain the Maven Build Lifecycle.
12. How does Maven download dependencies?
13. What are Maven plugins?
14. Where are Maven dependencies stored on your computer?
15. What is the default packaging type in Maven?