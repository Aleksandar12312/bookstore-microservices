package com.projekat.user_service.controller;

import com.projekat.user_service.dto.CartDTO;
import com.projekat.user_service.dto.UserDTO;
import com.projekat.user_service.model.Address;
import com.projekat.user_service.model.Role;
import com.projekat.user_service.model.User;
import com.projekat.user_service.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {
    private final UserService userService;


    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody UserDTO request) {
        User savedUser = userService.insertUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }


    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAll());
    }


    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Integer id) {
        return ResponseEntity.ok(userService.getById(id));
    }

    @GetMapping("/{username}")
    public ResponseEntity<User> getUserByUsername(@RequestParam String username) {
        return ResponseEntity.ok(userService.getByUsername(username));
    }


    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Integer id,
                                           @Valid @RequestBody UserDTO request) {
        User updatedUser = userService.update(id, request);
        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/roles")
    public ResponseEntity<Role> createRole(@Valid @RequestBody Role role) {
        userService.insertRole(role);
        return ResponseEntity.status(HttpStatus.CREATED).body(role);
    }


    @DeleteMapping("/roles/{id}")
    public ResponseEntity<Void> deleteRole(@PathVariable Integer id) {
        userService.deleteRole(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{userId}/address")
    public ResponseEntity<Address> getAddressByUserId(@PathVariable Integer userId) {
        Address address = userService.getAddressByUserId(userId);
        return ResponseEntity.ok(address);
    }
    @PostMapping("/createCart/{idUser}/cart")
    public ResponseEntity<CartDTO> createCartForUser(@PathVariable Integer idUser){
        CartDTO cart=userService.createCartForUser(idUser);
        return ResponseEntity.ok(cart);
    }
}
