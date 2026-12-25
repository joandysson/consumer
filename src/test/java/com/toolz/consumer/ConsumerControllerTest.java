package com.toolz.consumer;

import tools.jackson.databind.ObjectMapper;
import com.toolz.consumer.domain.User;
import com.toolz.consumer.application.service.UserService;
import com.toolz.consumer.infra.api.ConsumerController;
import com.toolz.consumer.infra.security.SecurityConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;
import java.time.LocalDateTime;

import org.springframework.test.context.TestPropertySource;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ConsumerController.class)
@Import(SecurityConfig.class)
@AutoConfigureMockMvc
@TestPropertySource(properties = {"server.port=0", "security.user.username=testuser", "security.user.password=testpassword", "SPRING_APPLICATION_NAME=consumer"})

public class ConsumerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testCreateUser() throws Exception {
        User user = new User();
        user.setName("Test User");
        user.setEmail("test@example.com");
        user.setPassword("password123");

        User savedUser = new User();
        savedUser.setId("a1b2c3d4-e5f6-7890-1234-567890abcdef");
        savedUser.setName("Test User");
        savedUser.setEmail("test@example.com");
        savedUser.setPassword(user.getPassword());
        savedUser.setCreatedAt(LocalDateTime.now());
        savedUser.setUpdatedAt(LocalDateTime.now());

        when(userService.createUser(any(User.class))).thenReturn(savedUser);

        mockMvc.perform(post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("a1b2c3d4-e5f6-7890-1234-567890abcdef"))
                .andExpect(jsonPath("$.name").value("Test User"))
                .andExpect(jsonPath("$.email").value("test@example.com"))
                .andExpect(jsonPath("$.password").exists())
                .andExpect(jsonPath("$.createdAt").exists())
                .andExpect(jsonPath("$.updatedAt").exists())
                .andExpect(jsonPath("$.deletedAt").doesNotExist());
    }

    @Test
    @WithMockUser
    public void testGetUserById() throws Exception {
        User user = new User();
        user.setId("a1b2c3d4-e5f6-7890-1234-567890abcdef");
        user.setName("Test User");
        user.setEmail("test@example.com");
        user.setPassword("password123");
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        when(userService.getUserById("a1b2c3d4-e5f6-7890-1234-567890abcdef")).thenReturn(Optional.of(user));

        mockMvc.perform(get("/users/a1b2c3d4-e5f6-7890-1234-567890abcdef"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("a1b2c3d4-e5f6-7890-1234-567890abcdef"))
                .andExpect(jsonPath("$.name").value("Test User"))
                .andExpect(jsonPath("$.email").value("test@example.com"))
                .andExpect(jsonPath("$.password").exists())
                .andExpect(jsonPath("$.createdAt").exists())
                .andExpect(jsonPath("$.updatedAt").exists())
                .andExpect(jsonPath("$.deletedAt").doesNotExist());
    }

    @Test
    @WithMockUser
    public void testUpdateUser() throws Exception {
        User updatedUser = new User();
        updatedUser.setId("a1b2c3d4-e5f6-7890-1234-567890abcdef");
        updatedUser.setName("Updated User");
        updatedUser.setEmail("updated@example.com");
        updatedUser.setPassword("newpassword123");
        updatedUser.setCreatedAt(LocalDateTime.now());
        updatedUser.setUpdatedAt(LocalDateTime.now());

        when(userService.updateUser(any(String.class), any(User.class))).thenReturn(updatedUser);

        mockMvc.perform(put("/users/a1b2c3d4-e5f6-7890-1234-567890abcdef")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedUser)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("a1b2c3d4-e5f6-7890-1234-567890abcdef"))
                .andExpect(jsonPath("$.name").value("Updated User"))
                .andExpect(jsonPath("$.email").value("updated@example.com"))
                .andExpect(jsonPath("$.password").exists())
                .andExpect(jsonPath("$.createdAt").exists())
                .andExpect(jsonPath("$.updatedAt").exists())
                .andExpect(jsonPath("$.deletedAt").doesNotExist());
    }

    @Test
    @WithMockUser
    public void testDeleteUser() throws Exception {
        mockMvc.perform(delete("/users/a1b2c3d4-e5f6-7890-1234-567890abcdef"))
                .andExpect(status().isNoContent());
    }

    @Test
    public void testGetUnauthenticated() throws Exception {
        mockMvc.perform(get("/users/a1b2c3d4-e5f6-7890-1234-567890abcdef"))
                .andExpect(status().isUnauthorized());
    }
}
