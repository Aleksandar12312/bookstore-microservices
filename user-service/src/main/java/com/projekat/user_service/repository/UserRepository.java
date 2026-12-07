package com.projekat.user_service.repository;

import com.projekat.user_service.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Integer> {


    public User findByUsername(String username);

}
