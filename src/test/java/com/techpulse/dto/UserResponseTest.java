package com.techpulse.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserResponseTest {

    @Test
    void testConstructor() {
        UserResponse response = new UserResponse(1L, "John Doe", "john@example.com");
        assertEquals(1L, response.id());
        assertEquals("John Doe", response.name());
        assertEquals("john@example.com", response.email());
    }

    @Test
    void testEquals() {
        UserResponse response1 = new UserResponse(1L, "John Doe", "john@example.com");
        UserResponse response2 = new UserResponse(1L, "John Doe", "john@example.com");
        UserResponse response3 = new UserResponse(2L, "Jane Smith", "jane@example.com");
        
        assertEquals(response1, response2);
        assertNotEquals(response1, response3);
    }

    @Test
    void testHashCode() {
        UserResponse response1 = new UserResponse(1L, "John Doe", "john@example.com");
        UserResponse response2 = new UserResponse(1L, "John Doe", "john@example.com");
        
        assertEquals(response1.hashCode(), response2.hashCode());
    }

    @Test
    void testToString() {
        UserResponse response = new UserResponse(1L, "John Doe", "john@example.com");
        String toString = response.toString();
        assertTrue(toString.contains("id=1"));
        assertTrue(toString.contains("name=John Doe"));
        assertTrue(toString.contains("email=john@example.com"));
    }

    @Test
    void testComponentAccessors() {
        UserResponse response = new UserResponse(1L, "John Doe", "john@example.com");
        
        assertEquals(1L, response.id());
        assertEquals("John Doe", response.name());
        assertEquals("john@example.com", response.email());
    }

    @Test
    void testWithNullValues() {
        UserResponse response = new UserResponse(null, null, null);
        assertNull(response.id());
        assertNull(response.name());
        assertNull(response.email());
    }

    @Test
    void testWithEmptyStrings() {
        UserResponse response = new UserResponse(1L, "", "");
        assertEquals(1L, response.id());
        assertEquals("", response.name());
        assertEquals("", response.email());
    }
}
