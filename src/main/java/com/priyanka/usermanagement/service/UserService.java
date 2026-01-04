package com.priyanka.usermanagement.service;

import com.priyanka.usermanagement.dto.UserRequestDto;
import com.priyanka.usermanagement.dto.UserResponseDto;
import com.priyanka.usermanagement.entity.User;
import com.priyanka.usermanagement.exception.UserNotFoundException;
import com.priyanka.usermanagement.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;



public interface UserService {

    UserResponseDto getUserById(Long id);

    UserResponseDto createUser(UserRequestDto request);

    Page<UserResponseDto> getAllUsers(Pageable pageable);

    Page<UserResponseDto> getUsers(String status, Pageable pageable);

    UserResponseDto updateUser(Long id, UserRequestDto userRequest);

    void deleteUser(Long id);

}