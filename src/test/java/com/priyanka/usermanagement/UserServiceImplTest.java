package com.priyanka.usermanagement;

import com.priyanka.usermanagement.dto.UserResponseDto;
import com.priyanka.usermanagement.entity.User;
import com.priyanka.usermanagement.exception.UserNotFoundException;
import com.priyanka.usermanagement.mapper.UserMapper;
import com.priyanka.usermanagement.repository.UserRepository;
import com.priyanka.usermanagement.service.impl.UserServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    private UserServiceImpl userService;

    @BeforeEach
    void setUp() {
        // ✅ Manual constructor injection (correct way)
        userService = new UserServiceImpl(userRepository, userMapper);
    }

    @Test
    void testGetUserById_Success() {
        User user = new User(1L, "Priyanka", "priyanka@mail.com", "ACTIVE");

        UserResponseDto dto =
                new UserResponseDto(1L, "Priyanka", "priyanka@mail.com", "ACTIVE");

        Mockito.when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        Mockito.when(userMapper.toResponseDto(user))
                .thenReturn(dto);

        UserResponseDto result = userService.getUserById(1L);

        Assertions.assertEquals("Priyanka", result.getName());
    }

    @Test
    void testGetUserById_NotFound() {
        Mockito.when(userRepository.findById(2L))
                .thenReturn(Optional.empty());

        Assertions.assertThrows(UserNotFoundException.class, () ->
                userService.getUserById(2L)
        );
    }
}
