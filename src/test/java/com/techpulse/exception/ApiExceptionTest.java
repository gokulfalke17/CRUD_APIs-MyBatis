package com.techpulse.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ApiExceptionTest {

    @Test
    void testApiExceptionConstructor() {
        String message = "Test error message";
        ApiException exception = new ApiException(message);
        
        assertEquals(message, exception.getMessage());
        assertNotNull(exception.getCause());
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    void testApiExceptionWithNullMessage() {
        ApiException exception = new ApiException(null);
        
        assertNull(exception.getMessage());
    }

    @Test
    void testApiExceptionWithEmptyMessage() {
        String message = "";
        ApiException exception = new ApiException(message);
        
        assertEquals(message, exception.getMessage());
        assertEquals("", exception.getMessage());
    }

    @Test
    void testApiExceptionInheritance() {
        ApiException exception = new ApiException("Test");
        
        assertTrue(exception instanceof RuntimeException);
        assertTrue(exception instanceof Exception);
    }

    @Test
    void testApiExceptionIsSealed() {
        assertTrue(ApiException.class.isSealed());
        assertEquals(1, ApiException.class.getPermittedSubclasses().length);
        assertEquals(UserNotFoundException.class, ApiException.class.getPermittedSubclasses()[0]);
    }
}
