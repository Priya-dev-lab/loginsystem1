package com.example.loginsystem1.c.service;

import com.example.loginsystem1.a.entities.UserData;
import com.example.loginsystem1.b.dtos.UserDto;
import com.example.loginsystem1.e.configurations.PasswordConfig;
import com.example.loginsystem1.g.repos.UserRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService {
    private final UserRepo repo;
    private final PasswordEncoder encoder;

    public UserService(UserRepo repo, PasswordEncoder encoder) {

        this.repo = repo;
        this.encoder = encoder;
    }

    public UserData register(UserDto dto){
        UserData user = UserData.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .password(encoder.encode(dto.getPassword()))
                .build();
        user.setRoles("ROLE_USER");
        return repo.save(user);
    }


   public UserData getByid(Long id){
        UserData user = repo.findById(id)
                .orElseThrow(()-> new RuntimeException("not found"));
        return user;
   }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserData user  = repo.findByUsername(username)
                .orElseThrow(()->new UsernameNotFoundException("not found by username "+username));
        return user;
    }
}
