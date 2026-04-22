package tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import service.User;
import service.UserRepository;
import service.UserService;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void testGetUserName_UserExists() {
        User user = new User(1, "John");
        when(userRepository.findById(1)).thenReturn(Optional.of(user));

        String name = userService.getUserName(1);

        assertEquals("John", name);
        verify(userRepository).findById(1);
    }

    @Test
    void testGetUserName_UserNotFound() {
        when(userRepository.findById(999)).thenReturn(Optional.empty());

        String name = userService.getUserName(999);

        assertEquals("User not found", name);
        verify(userRepository).findById(999);
    }

    @Test
    void testDeleteUser_Success() {
        when(userRepository.existsById(1)).thenReturn(true);

        boolean result = userService.deleteUser(1);

        assertTrue(result);
        verify(userRepository).deleteById(1);
    }

    @Test
    void testDeleteUser_NotFound() {
        when(userRepository.existsById(999)).thenReturn(false);

        boolean result = userService.deleteUser(999);

        assertFalse(result);
        verify(userRepository, never()).deleteById(anyInt());
    }
}