package com.example.loginsystem1.g.repos;

import com.example.loginsystem1.a.entities.UserData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository< UserData, Long > {

    public Optional<UserData> findByUsername(String username);

}
