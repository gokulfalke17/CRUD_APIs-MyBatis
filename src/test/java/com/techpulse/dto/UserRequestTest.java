package com.techpulse.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserRequestTest {

    @Test
    void testConstructor() {
        UserRequest request = new UserRequest("John Doe", "john@example.com");
        assertEquals("John Doe", request.name());
        assertEquals("john@example.com", request.email());
    }

    @Test
    void testEquals() {
        UserRequest request1 = new UserRequest("John Doe", "john@example.com");
        UserRequest request2 = new UserRequest("John Doe", "john@example.com");
        UserRequest request3 = new UserRequest("Jane Smith", "jane@example.com");
        
        assertEquals(request1, request2);
        assertNotEquals(request1, request3);
    }

    @Test
    void testHashCode() {
        UserRequest request1 = new UserRequest("John Doe", "john@example.com");
        UserRequest request2 = new UserRequest("John Doe", "john@example.com");
        
        assertEquals(request1.hashCode(), request2.hashCode());
    }

    @Test
    void testToString() {
        UserRequest request = new UserRequest("John Doe", "john@example.com");
        String toString = request.toString();
        assertTrue(toString.contains("John Doe"));
        assertTrue(toString.contains("john@example.com"));
    }

    @Test
    void testComponentAccessors() {
        UserRequest request = new UserRequest("John Doe", "john@example.com");
        
        assertEquals("John Doe", request.name());
        assertEquals("john@example.com", request.email());
    }

    @Test
    void testWithNullValues() {
        UserRequest request = new UserRequest(null, null);
        assertNull(request.name());
        assertNull(request.email());
    }

    @Test
    void testWithEmptyStrings() {
        UserRequest request = new UserRequest("", "");
        assertEquals("", request.name());
        assertEquals("", request.email());
    }
}
