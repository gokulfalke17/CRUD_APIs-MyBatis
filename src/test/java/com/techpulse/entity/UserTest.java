package com.techpulse.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void testNoArgsConstructor() {
        User user = new User();
        assertNull(user.getId());
        assertNull(user.getName());
        assertNull(user.getEmail());
    }

    @Test
    void testAllArgsConstructor() {
        User user = new User(1L, "John Doe", "john@example.com");
        assertEquals(1L, user.getId());
        assertEquals("John Doe", user.getName());
        assertEquals("john@example.com", user.getEmail());
    }

    @Test
    void testSettersAndGetters() {
        User user = new User();
        user.setId(2L);
        user.setName("Jane Smith");
        user.setEmail("jane@example.com");
        
        assertEquals(2L, user.getId());
        assertEquals("Jane Smith", user.getName());
        assertEquals("jane@example.com", user.getEmail());
    }

    @Test
    void testToString() {
        User user = new User(1L, "John Doe", "john@example.com");
        String toString = user.toString();
        assertTrue(toString.contains("id=1"));
        assertTrue(toString.contains("name=John Doe"));
        assertTrue(toString.contains("email=john@example.com"));
    }

    @Test
    void testEqualsAndHashCode() {
        User user1 = new User(1L, "John Doe", "john@example.com");
        User user2 = new User(1L, "John Doe", "john@example.com");
        User user3 = new User(2L, "Jane Smith", "jane@example.com");
        
        assertEquals(user1, user2);
        assertEquals(user1.hashCode(), user2.hashCode());
        assertNotEquals(user1, user3);
        assertNotEquals(user1.hashCode(), user3.hashCode());
    }
}
