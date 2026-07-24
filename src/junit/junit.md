# Testing

## Unit Testing Framework (JUnits)

- Prepare (set up a test environment, write methods...).
- Provide testing input.
- Run the test.
- Provide expected output.
- Perform assertion.
- Report the results.


## Test cases
We write our test cases of each unit in the same package structure (should be in test directory) with same class name along with test (it is just a naming convention, not necessary).

**Rules**:
1. We annotate each test method with `@Test` annotation.
2. We use assertion functions like `assertEqual()` to varify test cases.

example:
![basic test](img/img_1_basic_test.png)

## Test Annotation
![test annot](img/img_2_test_annotation.png)


## Assertion
![assertion](img/img_3_assertion.png)



## Surefire Plugin
Most IDE (like eclipse) provide us simple way to run test cases, but what if we want to run them from terminal or if we want to 
do it in some CI/CD pipelines?        
Here, comes surefire plugin it provides a way to run test cases from terminal. Just add this plugin in your plugins (if you are using maven, add it in `pom.xml`):     
```xml
   <plugin>
      <artifactId>maven-surefire-plugin</artifactId>
      <version>3.2.5</version>
    </plugin>
```

Now, you can run test cases from terminal by using `mvn test`.


## Supplier
So, we can display a custom message if any test case fails:  
```java
    @Test
    void testDivide(){
        Calc myCalc = new Calc();
        assertEquals(5, myCalc.divide(10, 2), "Wrong division");
    }
```


But, there is something more... We can use supplier interface as well, to do the same, but what is the difference in both mehtod?      
Well, supplier is evaluated only when the assertion gets incorrect, but simple string will be evaluated everytime.    
Supplier example:
```java
    @Test
    void testDivide(){
        Calc myCalc = new Calc();
        
        //Interface implementation using anonymous class:
        Supplier<String> sup = new Supplier<String>() {
            @Override
            public String get() {
                return "";
            }
        };
        
        //Using Lambda expression:
    
        assertEquals(5, myCalc.divide(10, 2), ()->"Wrong division");
    }
```


## Assertion Functions
### 1. `assertEquals()`
Result failure if two given values are not equal.

### 2. `assertNotEquals()`
Result failure if two given values are equal.

### 3. `assertTrue()`
Result failure when false is passed as argument in this function.

### 4. `assertArrayEquals()`
Works for arrays.    
It checks the actual array values in heap memory.    
If we use normal `assertEquals()`, it would have checked only the reference variable.

### 5. `assertThrows()`
It passes only if the given function generates an exception, otherwise get failed.
So, in this case it would get passes:
```java
    @Test
    void testSort_Exception(){
        int [] arr = null;
        assertThrows(NullPointerException.class, ()->Arrays.sort(arr));
        //we need to pass an executable here (as second expression), so we are using lambda...
    }
```

### 6. `fail()`
If execution reaches to this statement, it fails the test case.

### 7. `assertTimeout()`
Now, suppose if you are testing a unit that is taking too much time and you want to fail that test case if it does take 
more time than a certain limit, what would you do?   
You will use `assertTimeout()`:    

```java
    @Test
    void testDivide_Timeout(){
        Calc myCalc = new Calc();
        
        assertTimeout(Duration.ofMillis(1), ()->myCalc.divide(3,5));
        //It also requires executable.
    }
```
    
Now, this test case will fail if divide function takes more time than 1 millisecond. This is how they give us TLE -_- .

## `@BeforeEach` and `@AfterEach` 
You may have observed that, each time we are writing any test case, we have writing the code to initialize the object of a class
everytime. Now, suppose we have 50 tests, we will end up initializing 50 times. So, we have `@BeforeEach`, if we
annotate any function with it, that function will be called before every test case, so we can use it to initialize these types of variables.
```java
public class CalcTest {


    Calc myCalc;

    @BeforeEach
    void init() {

        myCalc = new Calc();
        System.out.println("Before test");
    }

    @Test
    void testDivide() {
        assertEquals(5, myCalc.divide(10, 2), () -> "Wrong division");
    }

    @Test
    void testDivide_Timeout() {
        assertTimeout(Duration.ofMillis(1), () -> myCalc.divide(3, 5));
    }

    @AfterEach
    void destroy() {
        System.out.println("After each");
    }
}
```
Similarly, we have `@AfterEach`, to destroy objects

## `@BeforeAll` and `@AfterAll`
These methods are called once before and after all the test cases, respectively (as name suggest). 
These are independent of instance, these are class oriented methods, so they should be static.
These methods get called even before the instance itself, so they are called before the constructor.



## `@TestInstance`
Everytime a test case gets called, it creates a new instance of the test class. **To stop this default behavior**
we use `@TestInstance`. It stops recreating new instance everytime.
```java

//@TestInstance(TestInstance.Lifecycle.PER_METHOD)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class CalcTest {


    Calc myCalc;

    @BeforeEach
    void init() {

        myCalc = new Calc();
        System.out.println("Before test");
    }

    @Test
    void testDivide() {
        Calc myCalc = new Calc();

        //Interface implementation using anonymous class:
        Supplier<String> sup = new Supplier<String>() {
            @Override
            public String get() {
                return "";
            }
        };

        //Using Lambda expression:
        assertEquals(5, myCalc.divide(10, 2), () -> "Wrong division");
    }
}
```

`PER_METHOD` is default behavior. Now, as we have set the test instance as `PER_CLASS`, the instance will be created
only once, so we don't need to make `BeforeAll` and `AfterAll` functions static, can make them non-static as well.











