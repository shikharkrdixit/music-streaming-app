package com.shikhar.musicstreaming.configuration;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {


    private static final String PVT_KEY = "MusicStreaming4466";

    private static final String ISSUER = "MusicStreamingApplication";


    public String generateToken(String username, String role) {
        return Jwts.builder()
                .setSubject(username)
                .claim("role", role)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setIssuer(ISSUER)
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(SignatureAlgorithm.HS512, PVT_KEY)
                .compact();
    }

    private Claims getClaims(String token) {
        return Jwts.parser().setSigningKey(PVT_KEY).parseClaimsJws(token).getBody();
    }

    public boolean validate(String token, String username) {
        return username.equals(extractUsername(token));
    }

    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }
}
