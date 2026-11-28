package com.example.loginsystem1.f.components;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtLogic  {

    @Value("${jwt.secret}")
    //bean .factory .annotaion package
    private String secretKey;

    @Value("${jwt.expiration}")
    private long expiration;


  public String generateToken(String username){
        Map<String,Object> claim = new HashMap<>();
         return createToken(claim,username);
  }

  public String createToken(Map<String,Object> claim, String username){
      //Jwt --> io.jsonwebtoken class
      return Jwts.builder()
              .claims(claim)
              .subject(username)
              .issuedAt(new Date())
              //util -->Date
              .expiration(new Date(System.currentTimeMillis()+ expiration))
              .signWith(getSignKey())
              .compact();
  }
//import javax.crypto.SecretKey , keys --> io.jsonwebtoken.security final class
    private SecretKey getSignKey() {
         byte[]  signKey = Decoders.BASE64.decode(secretKey);
      return Keys.hmacShaKeyFor(signKey);
    }

    public String extractUsername(String token){
        return extractClaim(token, Claims::getSubject);
    }

    private Claims extractAllClaims(String token){
      return Jwts.parser()
              .verifyWith(getSignKey())
              .build()
              .parseSignedClaims(token)
              .getPayload();
    }

    private  <T> T extractClaim(String token, Function<Claims, T> resolver){
      final Claims claim = extractAllClaims(token);
    return resolver.apply(claim);
    }

    //username validation from token
    public boolean validateToken(String token, UserDetails userDetails){
       String name = extractUsername(token);
       return name.equals(userDetails.getUsername());

    }




}

