package junitdemo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

// Class containing the string reversal method
class StringUtils {

    public static String reverse(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }
        return new StringBuilder(input).reverse().toString();
    }
}

// JUnit 5 Test class
public class StringTest {

    @Test
    void testReverseRegularString() {
        assertEquals("olleh", StringUtils.reverse("hello"));
        assertEquals("54321", StringUtils.reverse("12345"));
    }

    @Test
    void testReverseEmptyString() {
        assertEquals("", StringUtils.reverse(""));
    }

    @Test
    void testReverseNullInput() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            StringUtils.reverse(null);
        });
        assertEquals("Input string cannot be null", exception.getMessage());
    }
}
