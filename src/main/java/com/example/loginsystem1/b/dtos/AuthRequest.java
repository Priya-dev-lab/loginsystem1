package com.example.loginsystem1.b.dtos;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AuthRequest {

    private String username;
    private String password;
}
