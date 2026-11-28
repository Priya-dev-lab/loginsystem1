package com.example.loginsystem1.a.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Table(name =" UserData")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserData implements UserDetails {

    @NotBlank(message = "username cannot be empty")
    @Column(name ="Name")
    private  String  username;


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="Id")
    private  Long  id;


    @NotBlank(message = "password cannot be empty")
    @Column(name ="Password")
    @Size(min =6, message = "least 6 characters should be there")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY )
    private  String  password;


    @NotBlank(message = "email cannot be empty")
    @Column(name ="Email")
    @Email(message = "email is invalid")
    private  String  email;

    @NotBlank(message = "roles cannot be empty")
    @Column(name ="Roles")
    private String roles;


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(this.roles));
    }
}
