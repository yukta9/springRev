package com.example.demo.security;


import com.example.demo.model.UserModel;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JWTUtils {

    private String secret_key = "dsxdfgtyhnjknbvcxzaswedcvbghnmklpoijuhygfdswsxcfghbnmkjhbgfdsdfghj";
    private SecretKey my_secret_key = Keys.hmacShaKeyFor(secret_key.getBytes(StandardCharsets.UTF_8));
    public String buildToken(UserModel userModel){
        return Jwts.builder().signWith(my_secret_key).setIssuedAt(new Date()).setExpiration(new Date(System.currentTimeMillis()+ 60 * 60 * 1000)).setSubject(userModel.getEmail()).compact();
    }

    public String getEmailFromToken(String token){
        return Jwts.parserBuilder().setSigningKey(my_secret_key).build().parseClaimsJws(token).getBody().getSubject();
    }

    public boolean validateToken(String token, UserModel userModel){
        String email = getEmailFromToken(token);
        Date expDate = Jwts.parserBuilder().setSigningKey(my_secret_key).build().parseClaimsJws(token).getBody().getExpiration();
        if(email.equals(userModel.getEmail()) && expDate.after(new Date(System.currentTimeMillis()))){
            return true;
        }
        return false;
    }
}
