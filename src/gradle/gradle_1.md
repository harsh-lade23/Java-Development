# Gradle


## Difference between Gradle and Maven
1. Maven can be used in Java, while Gradle is available in Java, Kotlin, Groovy, Scala, C++ and Swift.
2. Maven requires installation on the machine to run the project, while Gradle doesn't.
3. Maven uses `pom.xml` file to add dependencies, gradle uses `build.gradle`.



## Gradle Project Structure:
![Project Structure](img/img_1_gradle_project_structure.png)

### What is Gradle Wrapper:
A set of script along with JAR files that allows our application to run without installation of Gradle manually on system.

### `build.gradle` structure:
![gradle build structure](img/img_2_build_gradle_structure.png)
Note:
If we have to change the default name of our jar file, we can add a jar block and use `archiveBaseName`:  
```groovy
jar{
    archiveBaseName = 'Nuvi'
}
```


## Imp commands
**gradle init**: initialize the Gradle.   
**gradle run**: build and run the project, but requires installation of Gradle in system.    
**gradlew.bat run**: run the build using wrapper on Gradle, doesn't require installation.    
**gradle clean**: clean the project files.   
**gradle build**: build the project.
