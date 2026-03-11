package com.pm.authservice.service;

import com.pm.authservice.model.User;
import com.pm.authservice.repository.UserRespository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRespository userRespository;

    public UserService(UserRespository userRespository){
        this.userRespository = userRespository;

    }

    public Optional<User> findByEmail(String email){
        return userRespository.findByEmail(email);
    }
}
