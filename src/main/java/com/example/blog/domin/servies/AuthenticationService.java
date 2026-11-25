package com.example.blog.domin.servies;

import org.springframework.security.core.userdetails.UserDetails;

public interface AuthenticationService {

    // Check email + password. Returns the user if valid, throws if not.
    UserDetails authenticate(String email, String password);

    // Turn a valid user into a JWT string.
    String generateToken(UserDetails userDetails);
    UserDetails validateToken(String token);

}