package com.priyanka.usermanagement.service.impl;

import com.priyanka.usermanagement.dto.UserRequestDto;
import com.priyanka.usermanagement.dto.UserResponseDto;
import com.priyanka.usermanagement.entity.User;
import com.priyanka.usermanagement.exception.UserNotFoundException;
import com.priyanka.usermanagement.mapper.UserMapper;
import com.priyanka.usermanagement.repository.UserRepository;
import com.priyanka.usermanagement.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

    private final UserRepository userRepository;
    private final UserMapper userMapper;


    public UserServiceImpl(UserRepository userRepository,
                           UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }


    @Override
    public UserResponseDto createUser(UserRequestDto userRequest) {

        log.info("Service: creating user with email {}", userRequest.getEmail());

        User user = userMapper.toEntity(userRequest);
        User savedUser = userRepository.save(user);
        log.info("User created successfully with id {}", savedUser.getId());
        return userMapper.toResponseDto(savedUser);
    }

    @Override
    public UserResponseDto getUserById(Long id) {
        log.debug("Service call: getUserById {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id " + id));
        return userMapper.toResponseDto(user);
       }

    @Override
    public Page<UserResponseDto> getAllUsers(Pageable pageable) {

        log.info("Fetching users list | page={} size={} sort={}",
                pageable.getPageNumber(),
                pageable.getPageSize(),
                pageable.getSort());
        Page<User> users = userRepository.findAll(pageable);
        return users.map(userMapper::toResponseDto);
    }



    @Override
    public Page<UserResponseDto> getUsers(String status, Pageable pageable) {

        Page<User> userPage;

        if (status == null || status.isBlank()) {
            userPage = userRepository.findAll(pageable);
        } else {
            userPage = userRepository.findByStatus(status, pageable);
        }

        // Entity → DTO conversion while keeping pagination metadata
        return userPage.map(userMapper::toResponseDto);
    }

    @Override
    public UserResponseDto updateUser(Long id, UserRequestDto userRequest) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id " + id));
        userMapper.updateEntity(userRequest, user);
        User updated = userRepository.save(user);
        return userMapper.toResponseDto(updated);
    }

    @Override
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id " + id));

        userRepository.delete(user);
    }


}
