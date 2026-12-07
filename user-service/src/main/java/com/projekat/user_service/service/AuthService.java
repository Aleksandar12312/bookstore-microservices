package com.projekat.user_service.service;

import com.projekat.user_service.dto.CartDTO;
import com.projekat.user_service.dto.RegisterRequest;
import com.projekat.user_service.exception.UserNotFoundException;
import com.projekat.user_service.feign.CartProxy;
import com.projekat.user_service.model.User;
import com.projekat.user_service.repository.RoleRepository;
import com.projekat.user_service.repository.UserRepository;
import com.projekat.user_service.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final CartProxy cartProxy;
    private final RoleRepository roleRepository;


    public String login(String username, String password) {
        User user = userRepository.findByUsername(username);

        if (user == null) {
            System.out.println("User not found for username: " + username);
            throw new UserNotFoundException("User not found");
        } else {
            System.out.println("User found: " + user.getUsername());
        }

        if (!passwordEncoder.matches(password, user.getPassword())) {
            System.out.println("Password does not match for username: " + username);
            throw new RuntimeException("Invalid credentials");
        } else {
            System.out.println("Password matches for username: " + username);
        }

        String token = jwtService.generateToken(user.getUsername());
        System.out.println("Generated JWT token: " + token);

        return token;
    }

    public String register(RegisterRequest  request) {
        User userPom=userRepository.findByUsername(request.getUsername());
        if (userPom!=null) {
            throw new RuntimeException("User already exists");
        }

        User user = new User();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setAddress(request.getAddress());
        user.setRole(roleRepository.findById(request.getRoleId()).get());

        userRepository.save(user);
        return "User created";
    }
    public CartDTO createCartForUser(Integer idUser){
        return cartProxy.createCartForUser(idUser);
    }
}
