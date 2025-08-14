package com.yostin.SpringLogin.controller;


import com.yostin.SpringLogin.dto.JwtResponse;
import com.yostin.SpringLogin.dto.LoginRequest;
import com.yostin.SpringLogin.dto.RegisterRequest;
import com.yostin.SpringLogin.entity.User;
import com.yostin.SpringLogin.security.jwt.JwtUtil;
import com.yostin.SpringLogin.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private JwtUtil jwtUtil;

    public AuthController(AuthenticationManager authenticationManager, UserService userService, JwtUtil jwtUtil) {
        this.authenticationManager = authenticationManager;
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<JwtResponse> register(@RequestBody RegisterRequest request){
        User user = userService.registerUser(request);
        String token = jwtUtil.generateToken(user.getUsername(),user.getRole());
        return ResponseEntity.ok(new JwtResponse(token,user.getRole()));
    }

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody LoginRequest request){
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );

            User user = userService.findByUsername(request.getUsername());
            String token = jwtUtil.generateToken(user.getUsername(), user.getRole());

            return ResponseEntity.ok(new JwtResponse(token,user.getRole()));
        } catch (BadCredentialsException e){
            throw new ArithmeticException("Credenciales incorrectas");
        }
    }
}
