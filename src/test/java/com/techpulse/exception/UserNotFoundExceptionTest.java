package com.techpulse.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserNotFoundExceptionTest {

    @Test
    void testUserNotFoundExceptionConstructor() {
        String message = "User not found";
        UserNotFoundException exception = new UserNotFoundException(message);
        
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("User with id"));
        assertTrue(exception instanceof ApiException);
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    void testUserNotFoundExceptionWithNumericMessage() {
        String idMessage = "123";
        UserNotFoundException exception = new UserNotFoundException(idMessage);
        
        assertEquals("User with id 123 not found", exception.getMessage());
    }

    @Test
    void testUserNotFoundExceptionWithNullMessage() {
        UserNotFoundException exception = new UserNotFoundException(null);
        
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("User with id"));
        assertTrue(exception.getMessage().contains("not found"));
    }

    @Test
    void testUserNotFoundExceptionWithEmptyMessage() {
        UserNotFoundException exception = new UserNotFoundException("");
        
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("User with id"));
        assertTrue(exception.getMessage().contains("not found"));
    }

    @Test
    void testUserNotFoundExceptionInheritance() {
        UserNotFoundException exception = new UserNotFoundException("1");
        
        assertTrue(exception instanceof ApiException);
        assertTrue(exception instanceof RuntimeException);
        assertTrue(exception instanceof Exception);
    }

    @Test
    void testUserNotFoundExceptionMessageFormat() {
        String testId = "456";
        UserNotFoundException exception = new UserNotFoundException(testId);
        String expectedMessage = "User with id 456 not found";
        
        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void testUserNotFoundExceptionIsFinal() {
        assertTrue(java.lang.reflect.Modifier.isFinal(UserNotFoundException.class.getModifiers()));
    }
}
