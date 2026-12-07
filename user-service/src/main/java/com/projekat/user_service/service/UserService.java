package com.projekat.user_service.service;

import com.projekat.user_service.dto.CartDTO;
import com.projekat.user_service.dto.UserDTO;
import com.projekat.user_service.exception.UserNotFoundException;
import com.projekat.user_service.feign.CartProxy;
import com.projekat.user_service.model.Address;
import com.projekat.user_service.model.Role;
import com.projekat.user_service.model.User;
import com.projekat.user_service.repository.RoleRepository;
import com.projekat.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final CartProxy cartProxy;

    public User insertUser(UserDTO request) {

        Role role = roleRepository.findById(request.getRoleId()).get();
        Address address=request.getAddress();

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setAddress(address);
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setRole(role);

        return userRepository.save(user);
    }

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public User getById(Integer id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found id:"+id));
    }

    public User update(Integer id, UserDTO request) {

        User user = getById(id);

        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setAddress(request.getAddress());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setRole(roleRepository.findById(request.getRoleId()).get());

        return userRepository.save(user);
    }

    public void delete(Integer id) {
        userRepository.deleteById(id);
    }
    public void insertRole(Role role) {
        roleRepository.save(role);
    }
    public void deleteRole(Integer id) {
        roleRepository.deleteById(id);
    }

    public Address getAddressByUserId(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found "+userId));
        return user.getAddress();
    }

    public User getByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public CartDTO createCartForUser(Integer idUser){
        return cartProxy.createCartForUser(idUser);
    }
}
