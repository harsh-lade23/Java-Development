package junit.testing.testing_maven.src.test.java.com.java_dev_testing;

import junit.testing.testing_maven.src.main.java.com.java_dev_testing.Calc;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.time.Duration;
import java.util.Arrays;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.*;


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

    @Test
    void testDivide_Timeout(){
        Calc myCalc = new Calc();

        assertTimeout(Duration.ofMillis(1), ()->myCalc.divide(3,5));
        //It also requires executable.
    }

    @AfterEach
    void destroy(){
        System.out.println("After each");
    }

    @Test
    void testSortException(){
        int [] arr = null;
        assertThrows(NullPointerException.class, ()->Arrays.sort(arr));
        //we need to pass an executable here (as second expression), so we are using lambda...
    }


}
