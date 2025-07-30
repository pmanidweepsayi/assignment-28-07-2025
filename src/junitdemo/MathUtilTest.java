package junitdemo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

// Class containing the method to test
class MathUtils {
    public static int square(int n) {
        return n * n;
    }
}

// JUnit 5 Test class
public class MathUtilTest {

    @Test
    public void testSquareWithPositiveNumbers() {
        assertEquals(9, MathUtils.square(3));
        assertEquals(100, MathUtils.square(10));
    }

    @Test
    public void testSquareWithZero() {
        assertEquals(0, MathUtils.square(0));
    }

    @Test
    public void testSquareWithNegativeNumbers() {
        assertEquals(25, MathUtils.square(-5));
    }
}
