package com.grocerystore.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.grocerystore.dao.UserDAO;
import com.grocerystore.model.User;
import com.grocerystore.service.impl.UserServiceImpl;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserDAO userDAO;

    @InjectMocks
    private UserServiceImpl userService;

    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setName("Test User");
        testUser.setEmail("test@example.com");
        testUser.setPassword("plainPassword");
        testUser.setAddress("123 Test Street");
    }

    @Test
    void testRegister_ShouldHashPasswordAndSaveUser() {
        // Given
        when(userDAO.save(any(User.class))).thenReturn(testUser);

        // When
        User result = userService.register(testUser);

        // Then
        assertNotNull(result);
        assertNotEquals("plainPassword", result.getPassword()); // Password should be hashed
        assertTrue(result.getPassword().startsWith("$2a$")); // BCrypt hash format
        verify(userDAO).save(testUser);
    }

    @Test
    void testFindByEmail_ShouldReturnUser() {
        // Given
        when(userDAO.findByEmail("test@example.com")).thenReturn(Optional.of(testUser));

        // When
        Optional<User> result = userService.findByEmail("test@example.com");

        // Then
        assertTrue(result.isPresent());
        assertEquals("test@example.com", result.get().getEmail());
        verify(userDAO).findByEmail("test@example.com");
    }

    @Test
    void testAuthenticate_WithValidCredentials_ShouldReturnTrue() {
        // Given
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String hashedPassword = encoder.encode("plainPassword");
        testUser.setPassword(hashedPassword);
        when(userDAO.findByEmail("test@example.com")).thenReturn(Optional.of(testUser));

        // When
        boolean result = userService.authenticate("test@example.com", "plainPassword");

        // Then
        assertTrue(result);
        verify(userDAO).findByEmail("test@example.com");
    }

    @Test
    void testAuthenticate_WithInvalidCredentials_ShouldReturnFalse() {
        // Given
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String hashedPassword = encoder.encode("plainPassword");
        testUser.setPassword(hashedPassword);
        when(userDAO.findByEmail("test@example.com")).thenReturn(Optional.of(testUser));

        // When
        boolean result = userService.authenticate("test@example.com", "wrongPassword");

        // Then
        assertFalse(result);
        verify(userDAO).findByEmail("test@example.com");
    }

    @Test
    void testAuthenticate_WithNonExistentUser_ShouldReturnFalse() {
        // Given
        when(userDAO.findByEmail("nonexistent@example.com")).thenReturn(Optional.empty());

        // When
        boolean result = userService.authenticate("nonexistent@example.com", "password");

        // Then
        assertFalse(result);
        verify(userDAO).findByEmail("nonexistent@example.com");
    }

    @Test
    void testLogin_WithValidCredentials_ShouldReturnUser() {
        // Given
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String hashedPassword = encoder.encode("plainPassword");
        testUser.setPassword(hashedPassword);
        when(userDAO.findByEmail("test@example.com")).thenReturn(Optional.of(testUser));

        // When
        Optional<User> result = userService.login("test@example.com", "plainPassword");

        // Then
        assertTrue(result.isPresent());
        assertEquals("test@example.com", result.get().getEmail());
    }

    @Test
    void testLogin_WithInvalidCredentials_ShouldReturnEmpty() {
        // Given
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String hashedPassword = encoder.encode("plainPassword");
        testUser.setPassword(hashedPassword);
        when(userDAO.findByEmail("test@example.com")).thenReturn(Optional.of(testUser));

        // When
        Optional<User> result = userService.login("test@example.com", "wrongPassword");

        // Then
        assertFalse(result.isPresent());
    }
}