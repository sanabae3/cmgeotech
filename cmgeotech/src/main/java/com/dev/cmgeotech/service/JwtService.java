package com.dev.cmgeotech.service;

import org.springframework.security.core.userdetails.UserDetails;

import java.util.Map;

public interface JwtService {
    String extractUsername(String token);
    boolean isTokenValid(String token, UserDetails userDetails);

    /**
     * Generates a JWT (JSON Web Token) string using the provided claims and user details.
     *
     * @param claims A map containing custom key-value pairs to be embedded in the token payload.
     * @param userDetails An object containing user-specific information (e.g., username, roles) used to personalize the token.
     * @return A signed JWT string that can be used for authenticating the user in subsequent requests.
     */
    String generateToken(Map<String, Object> claims, UserDetails userDetails);

}
