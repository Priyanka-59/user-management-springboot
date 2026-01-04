package com.priyanka.usermanagement;

import com.priyanka.usermanagement.controller.UserController;
import com.priyanka.usermanagement.dto.UserRequestDto;
import com.priyanka.usermanagement.dto.UserResponseDto;
import com.priyanka.usermanagement.exception.UserNotFoundException;
import com.priyanka.usermanagement.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(SpringExtension.class)
@WebMvcTest(UserController.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    private ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void testGetUserById_Success() throws Exception {
        UserResponseDto userDto = new UserResponseDto(1L, "Priyanka", "priyanka@mail.com","Active");
        Mockito.when(userService.getUserById(1L)).thenReturn(userDto);

        mockMvc.perform(get("/api/user/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Priyanka"))
                .andExpect(jsonPath("$.email").value("priyanka@mail.com"));
    }

    @Test
    void testGetUserById_NotFound() throws Exception {
        Mockito.when(userService.getUserById(2L))
                .thenThrow(new UserNotFoundException("User not found"));

        mockMvc.perform(get("/api/user/2"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("User not found"));
    }

    // ---------------- PUT ----------------
    @Test
    void testUpdateUser_Success() throws Exception {

        UserRequestDto requestDto =
                new UserRequestDto("Priyanka Updated", "updated@mail.com", "ACTIVE");

        UserResponseDto responseDto =
                new UserResponseDto(1L, "Priyanka Updated", "updated@mail.com", "ACTIVE");

        Mockito.when(userService.updateUser(Mockito.eq(1L), Mockito.any()))
                .thenReturn(responseDto);

        mockMvc.perform(put("/api/user/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Priyanka Updated"))
                .andExpect(jsonPath("$.email").value("updated@mail.com"));
    }

    // ---------------- DELETE ----------------
    @Test
    void testDeleteUser_Success() throws Exception {

        Mockito.doNothing().when(userService).deleteUser(1L);

        mockMvc.perform(delete("/api/user/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("User deleted successfully"));
    }
}
