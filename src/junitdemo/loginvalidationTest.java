package junitdemo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

// Class that contains the login validation logic
class LoginValidator {

    // Dummy valid credentials
    private static final String VALID_USERNAME = "admin";
    private static final String VALID_PASSWORD = "1234";

    public static boolean validateLogin(String username, String password) {
        if (username == null || password == null) {
            throw new IllegalArgumentException("Username or password cannot be null");
        }
        if (username.isEmpty() || password.isEmpty()) {
            throw new IllegalArgumentException("Username or password cannot be empty");
        }

        return username.equals(VALID_USERNAME) && password.equals(VALID_PASSWORD);
    }
}

// JUnit 5 test class for login validation
public class loginvalidationTest {

    @Test
    void testValidLogin() {
        assertTrue(LoginValidator.validateLogin("admin", "1234"));
    }

    @Test
    void testInvalidLogin() {
        assertFalse(LoginValidator.validateLogin("user", "wrongpass"));
        assertFalse(LoginValidator.validateLogin("admin", "wrongpass"));
        assertFalse(LoginValidator.validateLogin("wronguser", "1234"));
    }

    @Test
    void testEmptyInputs() {
        Exception ex1 = assertThrows(IllegalArgumentException.class, () -> {
            LoginValidator.validateLogin("", "1234");
        });
        assertEquals("Username or password cannot be empty", ex1.getMessage());

        Exception ex2 = assertThrows(IllegalArgumentException.class, () -> {
            LoginValidator.validateLogin("admin", "");
        });
        assertEquals("Username or password cannot be empty", ex2.getMessage());
    }

    @Test
    void testNullInputs() {
        Exception ex1 = assertThrows(IllegalArgumentException.class, () -> {
            LoginValidator.validateLogin(null, "1234");
        });
        assertEquals("Username or password cannot be null", ex1.getMessage());

        Exception ex2 = assertThrows(IllegalArgumentException.class, () -> {
            LoginValidator.validateLogin("admin", null);
        });
        assertEquals("Username or password cannot be null", ex2.getMessage());
    }
}
