package com.example.loginsystem1.d.controllers;

import com.example.loginsystem1.a.entities.UserData;
import com.example.loginsystem1.b.dtos.AuthRequest;
import com.example.loginsystem1.b.dtos.UserDto;
import com.example.loginsystem1.c.service.UserService;
import com.example.loginsystem1.f.components.JwtLogic;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/request")
public class UserController {
    private final UserService service;
    private final JwtLogic jwt;
    private final AuthenticationManager manager;

    public UserController(UserService service, JwtLogic jwt, AuthenticationManager manager) {
        this.service = service;
        this.jwt = jwt;
        this.manager = manager;
    }
    @PostMapping("/createUser")
    public ResponseEntity<UserData> register(@RequestBody UserDto dto){
        UserData user = service.register(dto);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }
    @GetMapping("/getUser/{id}")
    public ResponseEntity<UserData> getById(@PathVariable Long id){
        return new ResponseEntity<>(service.getByid(id),HttpStatus.FOUND);
    }
    @PostMapping("/generateToken")
    public String authenticateAndGetToken(@RequestBody AuthRequest authRequest) {
        Authentication auth = manager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authRequest.getUsername(),
                        authRequest.getPassword())
        );
        if (auth.isAuthenticated()) {
            return jwt.generateToken(authRequest.getUsername());
        } else {
            throw new UsernameNotFoundException("username not valid");
        }
    }

}

