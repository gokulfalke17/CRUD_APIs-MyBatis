package com.techpulse.service;

import com.techpulse.dto.UserRequest;
import com.techpulse.dto.UserResponse;
import com.techpulse.entity.User;
import com.techpulse.exception.UserNotFoundException;
import com.techpulse.mapper.UserMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserService userService;

    private User testUser;
    private UserRequest testUserRequest;

    @BeforeEach
    void setUp() {
        testUser = new User(1L, "John Doe", "john@example.com");
        testUserRequest = new UserRequest("John Doe", "john@example.com");
    }

    @Test
    void testCreateUser() {
        when(userMapper.insert(any(User.class))).thenAnswer(invocation -> {
            User user = invocation.getArgument(0);
            user.setId(1L);
            return null;
        });

        UserResponse response = userService.createUser(testUserRequest);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("John Doe", response.name());
        assertEquals("john@example.com", response.email());
        verify(userMapper, times(1)).insert(any(User.class));
    }

    @Test
    void testGetUserById() {
        when(userMapper.findById(1L)).thenReturn(testUser);

        UserResponse response = userService.getUserById(1L);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("John Doe", response.name());
        assertEquals("john@example.com", response.email());
        verify(userMapper, times(1)).findById(1L);
    }

    @Test
    void testGetUserByIdNotFound() {
        when(userMapper.findById(1L)).thenReturn(null);

        UserNotFoundException exception = assertThrows(
                UserNotFoundException.class,
                () -> userService.getUserById(1L)
        );

        assertEquals("User with id 1 not found", exception.getMessage());
        verify(userMapper, times(1)).findById(1L);
    }

    @Test
    void testGetAllUsers() {
        List<User> users = Arrays.asList(
                new User(1L, "John Doe", "john@example.com"),
                new User(2L, "Jane Smith", "jane@example.com")
        );
        when(userMapper.findAll()).thenReturn(users);

        List<UserResponse> responses = userService.getAllUsers();

        assertNotNull(responses);
        assertEquals(2, responses.size());
        assertEquals(1L, responses.get(0).id());
        assertEquals("John Doe", responses.get(0).name());
        assertEquals("john@example.com", responses.get(0).email());
        assertEquals(2L, responses.get(1).id());
        assertEquals("Jane Smith", responses.get(1).name());
        assertEquals("jane@example.com", responses.get(1).email());
        verify(userMapper, times(1)).findAll();
    }

    @Test
    void testGetAllUsersEmpty() {
        when(userMapper.findAll()).thenReturn(Arrays.asList());

        List<UserResponse> responses = userService.getAllUsers();

        assertNotNull(responses);
        assertEquals(0, responses.size());
        verify(userMapper, times(1)).findAll();
    }

    @Test
    void testUpdateUser() {
        UserRequest updateRequest = new UserRequest("Updated Name", "updated@example.com");
        when(userMapper.update(any(User.class))).thenReturn(1);

        UserResponse response = userService.updateUser(1L, updateRequest);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("Updated Name", response.name());
        assertEquals("updated@example.com", response.email());
        verify(userMapper, times(1)).update(any(User.class));
    }

    @Test
    void testUpdateUserNotFound() {
        UserRequest updateRequest = new UserRequest("Updated Name", "updated@example.com");
        when(userMapper.update(any(User.class))).thenReturn(0);

        UserNotFoundException exception = assertThrows(
                UserNotFoundException.class,
                () -> userService.updateUser(1L, updateRequest)
        );

        assertEquals("User with id 1 not found", exception.getMessage());
        verify(userMapper, times(1)).update(any(User.class));
    }

    @Test
    void testDeleteUser() {
        when(userMapper.deleteById(1L)).thenReturn(1);

        assertDoesNotThrow(() -> userService.deleteUser(1L));
        verify(userMapper, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteUserNotFound() {
        when(userMapper.deleteById(1L)).thenReturn(0);

        UserNotFoundException exception = assertThrows(
                UserNotFoundException.class,
                () -> userService.deleteUser(1L)
        );

        assertEquals("User with id 1 not found", exception.getMessage());
        verify(userMapper, times(1)).deleteById(1L);
    }
}
