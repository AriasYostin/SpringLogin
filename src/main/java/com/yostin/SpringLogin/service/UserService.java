package com.yostin.SpringLogin.service;

import com.yostin.SpringLogin.dto.RegisterRequest;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import com.yostin.SpringLogin.entity.User;
import com.yostin.SpringLogin.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User registerUser (RegisterRequest registerRequest){
        if (userRepository.findByUsername(registerRequest.getUsername()).isPresent()){
            throw new RuntimeException("El Usuario ya existe...");
        }

        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setRole(registerRequest.getRole());

        return userRepository.save(user);

    }

    public User findByUsername(String username){
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Credenciales Inconrrectas"));
    }
}
