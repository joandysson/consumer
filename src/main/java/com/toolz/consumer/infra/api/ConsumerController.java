package com.toolz.consumer.infra.api;

import com.toolz.consumer.application.service.UserService;
import com.toolz.consumer.domain.User;
import com.toolz.consumer.infra.DTO.UserRequestDTO;
import com.toolz.consumer.infra.DTO.UserResponseDTO;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
@AllArgsConstructor
public class ConsumerController {

    private final UserService userService;

    @PostMapping
    public UserResponseDTO createUser(@Valid @RequestBody UserRequestDTO userRequestDTO) {
        User user = new User();
        user.setName(userRequestDTO.name());
        user.setEmail(userRequestDTO.email());
        user.setPassword(userRequestDTO.password());
        User createdUser = userService.createUser(user);
        return new UserResponseDTO(createdUser.getId(), createdUser.getName(), createdUser.getEmail(), createdUser.getPassword(), createdUser.getCreatedAt(), createdUser.getUpdatedAt(), createdUser.getDeletedAt());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable String id) {
        return userService.getUserById(id)
                .map(user -> new UserResponseDTO(user.getId(), user.getName(), user.getEmail(), user.getPassword(), user.getCreatedAt(), user.getUpdatedAt(), user.getDeletedAt()))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<UserResponseDTO> getAllUsers() {
        return userService.getAllUsers().stream()
                .map(user -> new UserResponseDTO(user.getId(), user.getName(), user.getEmail(), user.getPassword(), user.getCreatedAt(), user.getUpdatedAt(), user.getDeletedAt()))
                .collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable String id, @Valid @RequestBody UserRequestDTO userRequestDTO) {
        try {
            User userDetails = new User();
            userDetails.setName(userRequestDTO.name());
            userDetails.setEmail(userRequestDTO.email());
            userDetails.setPassword(userRequestDTO.password());
            User updatedUser = userService.updateUser(id, userDetails);
            return ResponseEntity.ok(new UserResponseDTO(updatedUser.getId(), updatedUser.getName(), updatedUser.getEmail(), updatedUser.getPassword(), updatedUser.getCreatedAt(), updatedUser.getUpdatedAt(), updatedUser.getDeletedAt()));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable String id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
