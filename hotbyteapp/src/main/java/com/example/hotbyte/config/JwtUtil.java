package com.example.hotbyte.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    // ✅ Secret key (minimum 32 characters)
    private static final String SECRET =
            "mySuperSecretKeyForJwtAuthentication123456";

    // ✅ Generate signing key
    private final Key key =
            Keys.hmacShaKeyFor(SECRET.getBytes());

    // ✅ Token expiration (1 hour)
    private final long EXPIRATION =
            1000 * 60 * 60;

    // ✅ GENERATE TOKEN WITH ROLE
    public String generateToken(String email, String role) {

        return Jwts.builder()

                .setSubject(email)

                // 🔥 Store role inside token
                .claim("role", role)

                .setIssuedAt(new Date())

                .setExpiration(
                        new Date(System.currentTimeMillis() + EXPIRATION)
                )

                .signWith(key, SignatureAlgorithm.HS256)

                .compact();
    }

    // ✅ Extract email from token
    public String extractUsername(String token) {

        return extractClaims(token).getSubject();
    }

    // ✅ Extract role from token
    public String extractRole(String token) {

        return extractClaims(token)
                .get("role", String.class);
    }

    // ✅ Validate token
    public boolean validateToken(String token) {

        try {

            extractClaims(token);

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    // ✅ Extract all claims
    private Claims extractClaims(String token) {

        return Jwts.parserBuilder()

                .setSigningKey(key)

                .build()

                .parseClaimsJws(token)

                .getBody();
    }
}