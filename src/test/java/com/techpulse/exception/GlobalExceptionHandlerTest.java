package com.techpulse.exception;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler exceptionHandler;

    @BeforeEach
    void setUp() {
        exceptionHandler = new GlobalExceptionHandler();
        MockHttpServletRequest request = new MockHttpServletRequest();
        RequestContextHolder.setRequestAttributes(new ServletRequestAttributes(request));
    }

    @Test
    void testHandleApiException() {
        String errorMessage = "Test error message";
        ApiException exception = new ApiException(errorMessage);

        ResponseEntity<Map<String, Object>> response = exceptionHandler.handle(exception);

        assertEquals(404, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals(errorMessage, response.getBody().get("error"));
        assertNotNull(response.getBody().get("timestamp"));
    }

    @Test
    void testHandleUserNotFoundException() {
        UserNotFoundException exception = new UserNotFoundException("123");

        ResponseEntity<Map<String, Object>> response = exceptionHandler.handle(exception);

        assertEquals(404, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals("User with id 123 not found", response.getBody().get("error"));
        assertNotNull(response.getBody().get("timestamp"));
    }

    @Test
    void testHandleApiExceptionWithNullMessage() {
        ApiException exception = new ApiException(null);

        ResponseEntity<Map<String, Object>> response = exceptionHandler.handle(exception);

        assertEquals(404, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertNull(response.getBody().get("error"));
        assertNotNull(response.getBody().get("timestamp"));
    }

    @Test
    void testHandleApiExceptionWithEmptyMessage() {
        ApiException exception = new ApiException("");

        ResponseEntity<Map<String, Object>> response = exceptionHandler.handle(exception);

        assertEquals(404, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals("", response.getBody().get("error"));
        assertNotNull(response.getBody().get("timestamp"));
    }

    @Test
    void testResponseStructure() {
        String errorMessage = "Test error";
        ApiException exception = new ApiException(errorMessage);

        ResponseEntity<Map<String, Object>> response = exceptionHandler.handle(exception);
        Map<String, Object> body = response.getBody();

        assertNotNull(body);
        assertEquals(2, body.size());
        assertTrue(body.containsKey("error"));
        assertTrue(body.containsKey("timestamp"));
        assertEquals(errorMessage, body.get("error"));
        assertNotNull(body.get("timestamp"));
    }

    @Test
    void testTimestampIsCurrent() {
        ApiException exception = new ApiException("Test");
        long beforeRequest = System.currentTimeMillis();

        ResponseEntity<Map<String, Object>> response = exceptionHandler.handle(exception);
        long afterRequest = System.currentTimeMillis();

        Object timestamp = response.getBody().get("timestamp");
        assertNotNull(timestamp);
        
        if (timestamp instanceof java.time.LocalDateTime) {
            java.time.LocalDateTime responseTime = (java.time.LocalDateTime) timestamp;
            java.time.LocalDateTime now = java.time.LocalDateTime.now();
            assertTrue(responseTime.isBefore(now.plusSeconds(1)));
            assertTrue(responseTime.isAfter(now.minusSeconds(1)));
        }
    }
}
